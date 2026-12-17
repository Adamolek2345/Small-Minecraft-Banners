#!/usr/bin/env bash
# Builds one jar each for Minecraft 26.1.x, 26.2 and 26.3 into ./dist
set -e
VER=$(grep '^mod_version' gradle.properties | cut -d= -f2)
mkdir -p dist

build() {
	./gradlew clean build -Pminecraft_version="$1" -Pminecraft_range="$2"
	cp "build/libs/short-wall-banners-${VER}+$1.jar" dist/
}

build 26.1.2 "~26.1"
build 26.2   "~26.2"
build 26.3   "~26.3"

echo "Done. Jars are in ./dist"
