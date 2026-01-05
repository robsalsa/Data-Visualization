$ErrorActionPreference = "stop" #this is so at the very first error it encounters causes it to stop
                                #idk if this is ideal but its definetely safer to do

$MVN = "C:\Users\Rober\.maven\maven-3.9.12\bin\mvn.cmd" #this is the command prefix. Think npm, npx, cd, or anything else similar

Write-Host "California Data Backend Health-Check" -ForegroundColor White

# Test 1: Clean-Up - Removal of old build files
Write-Host "[1/5] Cleaning old build files..." -ForegroundColor White
& $MVN clean 
if($LASTEXITCODE -ne 0){
    Write-Host "CLEANING FAILED" -ForegroundColor Red
    exit 1
}
Write-Host "CLEANING SUCCESSFUL" -ForegroundColor Green
Write-Host ""

# Test 2: Compile - This is a new compile to test the build function
Write-Host "[2/5] Compiling project..." -ForegroundColor White
& $MVN compile
if($LASTEXITCODE -ne 0){
    Write-Host "COMPILE FAILED" -ForegroundColor Red
    exit 1
}
Write-Host "COMPILE SUCCESSFUL" -ForegroundColor Green
Write-Host ""

# Test  3: This is an actual test of everything compiled
Write-Host "[3/5] Testing project..." -ForegroundColor White
& $MVN test
if ($LASTEXITCODE -ne 0){
    Write-Host "TEST FAILED" -ForegroundColor Red
    exit 1
}
Write-Host "TEST SUCCESSFUL" -ForegroundColor Green
Write-Host ""

# Test 4: Package - Making a Jar File
Write-Host "[4/5] Package Creation..." -ForegroundColor White
& $MVN package
if ($LASTEXITCODE -ne 0){
    Write-Host "PACKAGE FAILED" -ForegroundColor Red
    exit 1
}
Write-Host "PACKAGE SUCCESSFUL" -ForegroundColor Green
Write-Host ""

#Test 5: Dependency Tree - show all downloaded dependencies
Write-Host "[5/5] Dependency Tree..." -ForegroundColor White
& $MVN dependency:tree
if($LASTEXITCODE -ne 0){
    Write-Host "DEPENDENCY TREE FAILED" -ForegroundColor Red
    exit 1
}
Write-Host "DEPENDENCY TREE SUCCESSFUL" -ForegroundColor Green
Write-Host ""

# Success of all tests 
Write-Host "HEALTH CHECK PASSED" -ForegroundColor Green




