<#
.SYNOPSIS
    Android-Design-System v1.0 自动化一致性与合规回归校验脚本（兼容 Windows PowerShell 5.1）。
.DESCRIPTION
    自动定位仓库根目录，依次验证：
    1. DTCG JSON 语法、{alias} 别名可达性与色彩角色键集对齐
    2. Kotlin Compose 参考骨架（DesignTokens.kt / AppTheme.kt）1:1 映射与括号平衡
    3. 全仓库 Markdown 本地相对链接零死链
    4. 02-android-design-system 零 Jetpack Compose 代码标识符泄漏
    5. 核心规范与模板零硬编码品牌十六进制色值预设
    6. 02 设计子规范五段式结构与来源标签完整性
    7. 04 AI 工作流核心闭环要素完整性
#>

$ErrorActionPreference = 'Stop'
$root = Split-Path -Path $PSScriptRoot -Parent
$failures = New-Object System.Collections.Generic.List[string]

function Add-CheckResult {
    param(
        [string]$Name,
        [bool]$Passed,
        [string]$Detail
    )
    if ($Passed) {
        Write-Host "[PASS] $Name - $Detail" -ForegroundColor Green
    } else {
        Write-Host "[FAIL] $Name - $Detail" -ForegroundColor Red
        $script:failures.Add("$Name : $Detail")
    }
}

function Resolve-TokenPath {
    param($RootObj, [string]$PathStr)
    $parts = $PathStr.Split('.')
    $curr = $RootObj
    foreach ($p in $parts) {
        if ($null -eq $curr) { return $false }
        $prop = $curr.PSObject.Properties[$p]
        if ($null -eq $prop) { return $false }
        $curr = $prop.Value
    }
    return ($null -ne $curr -and $null -ne $curr.PSObject.Properties['$value'])
}

# 1. DTCG JSON & Alias & Color Role Set Check
$tokensPath = Join-Path $root '02-android-design-system\TOKENS.json'
$projTokensPath = Join-Path $root '05-project-template\PROJECT_TOKENS.json'
$tokensRaw = Get-Content -Path $tokensPath -Raw -Encoding UTF8
$projTokensRaw = Get-Content -Path $projTokensPath -Raw -Encoding UTF8
$tokensObj = $tokensRaw | ConvertFrom-Json
$projTokensObj = $projTokensRaw | ConvertFrom-Json

$aliasMatches = [regex]::Matches($tokensRaw, '\{([a-zA-Z0-9_.]+)\}')
$uniqueAliases = $aliasMatches | ForEach-Object { $_.Groups[1].Value } | Sort-Object -Unique
$brokenAliases = @($uniqueAliases | Where-Object { -not (Resolve-TokenPath -RootObj $tokensObj -PathStr $_) })

$lightKeys = ($tokensObj.semantic.color.light.PSObject.Properties.Name | Sort-Object) -join ','
$darkKeys = ($tokensObj.semantic.color.dark.PSObject.Properties.Name | Sort-Object) -join ','
$pLightKeys = ($projTokensObj.semantic.color.light.PSObject.Properties.Name | Sort-Object) -join ','
$pDarkKeys = ($projTokensObj.semantic.color.dark.PSObject.Properties.Name | Sort-Object) -join ','
$statusKeys = ($tokensObj.semantic.color.status.PSObject.Properties.Name | Sort-Object) -join ','
$pStatusKeys = ($projTokensObj.semantic.color.status.PSObject.Properties.Name | Sort-Object) -join ','
$keysAligned = ($lightKeys -eq $darkKeys) -and ($pLightKeys -eq $lightKeys) -and ($pDarkKeys -eq $darkKeys) -and ($pStatusKeys -eq $statusKeys)

Add-CheckResult -Name '1. DTCG JSON & Aliases' `
    -Passed (($brokenAliases.Count -eq 0) -and $keysAligned) `
    -Detail ("aliases=$($uniqueAliases.Count), broken=$($brokenAliases.Count), colorRoleAligned=$keysAligned")

# 2. Kotlin Examples Token 1:1 Parity & Syntax Balance
$dtKt = Get-Content -Path (Join-Path $root '03-compose-architecture\examples\DesignTokens.kt') -Raw -Encoding UTF8
$atKt = Get-Content -Path (Join-Path $root '03-compose-architecture\examples\AppTheme.kt') -Raw -Encoding UTF8

$roles15 = @('displayLarge','displayMedium','displaySmall','headlineLarge','headlineMedium','headlineSmall','titleLarge','titleMedium','titleSmall','bodyLarge','bodyMedium','bodySmall','labelLarge','labelMedium','labelSmall')
$missingRoles = @($roles15 | Where-Object { -not $atKt.Contains("$_ = TextStyle") })
$shapesOk = $atKt.Contains('RoundedCornerShape(4.dp)') -and $atKt.Contains('RoundedCornerShape(8.dp)') -and $atKt.Contains('RoundedCornerShape(12.dp)') -and $atKt.Contains('RoundedCornerShape(16.dp)') -and $atKt.Contains('RoundedCornerShape(28.dp)')
$dimsOk = $dtKt.Contains('minTouchTarget: Dp = 48.dp') -and $dtKt.Contains('navigationBarHeight: Dp = 80.dp') -and $dtKt.Contains('topAppBarHeightCompact: Dp = 64.dp')
$elevOk = @('level0: Dp = 0.dp','level1: Dp = 1.dp','level2: Dp = 3.dp','level3: Dp = 6.dp','level4: Dp = 8.dp','level5: Dp = 12.dp') | ForEach-Object { $dtKt.Contains($_) } | Where-Object { -not $_ }
$motionOk = $dtKt.Contains('val enterEasing') -and $dtKt.Contains('val exitEasing') -and $dtKt.Contains('val standardEasing')
$dtBal = (([regex]::Matches($dtKt, '\{')).Count -eq ([regex]::Matches($dtKt, '\}')).Count) -and (([regex]::Matches($dtKt, '\(')).Count -eq ([regex]::Matches($dtKt, '\)')).Count)
$atBal = (([regex]::Matches($atKt, '\{')).Count -eq ([regex]::Matches($atKt, '\}')).Count) -and (([regex]::Matches($atKt, '\(')).Count -eq ([regex]::Matches($atKt, '\)')).Count)

$ktOk = ($missingRoles.Count -eq 0) -and $shapesOk -and $dimsOk -and ($elevOk.Count -eq 0) -and $motionOk -and $dtBal -and $atBal
Add-CheckResult -Name '2. Kotlin Examples Parity & Syntax' `
    -Passed $ktOk `
    -Detail ("rolesMissing=$($missingRoles.Count), shapes=$shapesOk, dims=$dimsOk, motion=$motionOk, balance=$($dtBal -and $atBal)")

# 3. Markdown Local Relative Links Check
$allFiles = Get-ChildItem -Path $root -Recurse -File | Where-Object { $_.FullName -notmatch '\\(\.git|playground)\\' }
$mdFiles = $allFiles | Where-Object { $_.Extension -eq '.md' }
$linkCount = 0
$brokenLinks = New-Object System.Collections.Generic.List[string]
foreach ($f in $mdFiles) {
    $content = Get-Content -Path $f.FullName -Raw -Encoding UTF8
    $matches = [regex]::Matches($content, '\[[^\]]+\]\(([^)#]+)(?:#[^)]*)?\)')
    foreach ($m in $matches) {
        $target = $m.Groups[1].Value
        if ($target -match '^https?://') { continue }
        $linkCount++
        $resolved = Join-Path (Split-Path $f.FullName -Parent) $target
        if (-not (Test-Path $resolved)) {
            $brokenLinks.Add("$($f.Name)->$target")
        }
    }
}
Add-CheckResult -Name '3. Markdown Relative Links' `
    -Passed ($brokenLinks.Count -eq 0) `
    -Detail ("mdFiles=$($mdFiles.Count), linksChecked=$linkCount, broken=$($brokenLinks.Count) [$($brokenLinks -join '; ')]")

# 4. 02-android-design-system Decoupling Check
$composeTerms = @('@Composable', 'RoundedCornerShape', 'LazyColumn', 'Modifier.', 'MaterialTheme.', 'CompositionLocal', 'Scaffold(')
$p2Files = Get-ChildItem -Path (Join-Path $root '02-android-design-system') -File
$composeLeaks = New-Object System.Collections.Generic.List[string]
foreach ($f in $p2Files) {
    $raw = Get-Content -Path $f.FullName -Raw -Encoding UTF8
    foreach ($term in $composeTerms) {
        if ($raw.Contains($term)) { $composeLeaks.Add("$($f.Name):$term") }
    }
}
Add-CheckResult -Name '4. 02 Design-Code Decoupling' `
    -Passed ($composeLeaks.Count -eq 0) `
    -Detail ("leaks=$($composeLeaks.Count)")

# 5. No Hardcoded Brand Hex Color Check
$hexTargets = @(
    Get-ChildItem -Path (Join-Path $root '02-android-design-system'), (Join-Path $root '03-compose-architecture'), (Join-Path $root '04-ai-workflow'), (Join-Path $root '05-project-template') -Recurse -File
) + @(
    Get-Item (Join-Path $root 'README.md'), (Join-Path $root 'AGENTS.md'), (Join-Path $root 'CLAUDE.md'), (Join-Path $root 'references\VALIDATION_DRY_RUN.md')
)
$hexHits = New-Object System.Collections.Generic.List[string]
foreach ($f in $hexTargets) {
    $lines = Get-Content -Path $f.FullName -Encoding UTF8
    for ($i = 0; $i -lt $lines.Count; $i++) {
        if ($lines[$i] -match '(0x[0-9A-Fa-f]{6,8}|#[0-9A-Fa-f]{6,8})') {
            $hexHits.Add("$($f.Name):$($i + 1)")
        }
    }
}
Add-CheckResult -Name '5. Zero Brand Hex Presets' `
    -Passed ($hexHits.Count -eq 0) `
    -Detail ("hits=$($hexHits.Count)")

# 6. Five-Part Rule Structure & Source Tags in 02 Sub-specs
$subSpecs = @('COLOR_SYSTEM.md','TYPOGRAPHY.md','SPACING_LAYOUT.md','SHAPES_ELEVATION.md','ICONOGRAPHY.md','COMPONENTS.md','NAVIGATION.md','MOTION.md')
$badSubSpecs = New-Object System.Collections.Generic.List[string]
foreach ($name in $subSpecs) {
    $raw = Get-Content -Path (Join-Path $root "02-android-design-system\$name") -Raw -Encoding UTF8
    $ok = $raw.Contains('设计目的') -and $raw.Contains('具体规则') -and $raw.Contains('设计依据') -and $raw.Contains('例外情况') -and ($raw -match '\[(OFFICIAL-M3|OFFICIAL-ANDROID|HIG-PRINCIPLE|DTCG-SPEC|RECOMMENDED|PROJECT-CUSTOM)\]')
    if (-not $ok) { $badSubSpecs.Add($name) }
}
Add-CheckResult -Name '6. 02 Five-Part Structure & Tags' `
    -Passed ($badSubSpecs.Count -eq 0) `
    -Detail ("checked=$($subSpecs.Count), nonCompliant=$($badSubSpecs.Count)")

# 7. 04 AI Workflow Closure Elements
$aiInst = Get-Content -Path (Join-Path $root '04-ai-workflow\AI_INSTRUCTIONS.md') -Raw -Encoding UTF8
$uiAudit = Get-Content -Path (Join-Path $root '04-ai-workflow\UI_AUDIT.md') -Raw -Encoding UTF8
$uiTest = Get-Content -Path (Join-Path $root '04-ai-workflow\UI_TESTING.md') -Raw -Encoding UTF8
$uiAcc = Get-Content -Path (Join-Path $root '04-ai-workflow\UI_ACCEPTANCE.md') -Raw -Encoding UTF8
$wfOk = $aiInst.Contains('阶段 8') -and $aiInst.Contains('等待确认') -and $aiInst.Contains('工程保护红线') `
    -and $uiAudit.Contains('Lens 1') -and $uiAudit.Contains('Lens 5') -and $uiAudit.Contains('Craft 工艺自检 6 问') `
    -and $uiTest.Contains('已实测通过') -and $uiTest.Contains('未验证') `
    -and $uiAcc.Contains('APPROVED') -and $uiAcc.Contains('REJECTED')
Add-CheckResult -Name '7. 04 AI Workflow Closure' `
    -Passed $wfOk `
    -Detail ("allWorkflowGatesPresent=$wfOk")

Write-Host ''
if ($failures.Count -gt 0) {
    Write-Host ("Verification FAILED with $($failures.Count) issue(s).") -ForegroundColor Red
    exit 1
}
Write-Host 'All 7 Android-Design-System verification checks PASSED.' -ForegroundColor Green
exit 0
