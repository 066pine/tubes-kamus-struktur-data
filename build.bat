@echo off
chcp 65001 >nul
cd /d "%~dp0"
if not exist out mkdir out
powershell -NoProfile -Command "$files = Get-ChildItem -Recurse -Filter *.java 'src/main/java' | ForEach-Object { '\"' + $_.FullName.Replace('\','/') + '\"' }; $files | Set-Content -Encoding ascii sources.txt"
javac -encoding UTF-8 -d out @sources.txt
if errorlevel 1 (
    echo COMPILE GAGAL. Periksa pesan error di atas.
    del sources.txt
    exit /b 1
)
xcopy /E /I /Y "src\main\resources\*" "out\" >nul
del sources.txt
echo BUILD SELESAI. Jalankan dengan: run.bat
