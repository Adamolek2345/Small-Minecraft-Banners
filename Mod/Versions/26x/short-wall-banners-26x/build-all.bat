@echo off
setlocal
for /f "tokens=2 delims==" %%a in ('findstr /b "mod_version" gradle.properties') do set VER=%%a
if not exist dist mkdir dist

call gradlew.bat clean build -Pminecraft_version=26.1.2 -Pminecraft_range=~26.1 || exit /b 1
copy /y "build\libs\short-wall-banners-%VER%+26.1.2.jar" dist\

call gradlew.bat clean build -Pminecraft_version=26.2 -Pminecraft_range=~26.2 || exit /b 1
copy /y "build\libs\short-wall-banners-%VER%+26.2.jar" dist\

call gradlew.bat clean build -Pminecraft_version=26.3 -Pminecraft_range=~26.3 || exit /b 1
copy /y "build\libs\short-wall-banners-%VER%+26.3.jar" dist\

echo Done. Jars are in dist\
