# Short Wall Banners (Fabric 26.1 / 26.2 / 26.3)

Wall-mounted banners render ~1 block tall instead of ~1.67. Ground banners, banner items,
the loom preview and shields are untouched. Client-side only, no Fabric API needed.

## Build
Needs JDK 25 (Gradle must run on Java 25 too).

    # copy gradlew + gradle/ from any recent Fabric project, then:
    ./gradlew wrapper --gradle-version latest
    ./build-all.sh          # Windows: build-all.bat

Jars land in dist/:
- short-wall-banners-1.0.0+26.1.2.jar  (runs on 26.1.x)
- short-wall-banners-1.0.0+26.2.jar
- short-wall-banners-1.0.0+26.3.jar

Single version: ./gradlew build -Pminecraft_version=26.3 -Pminecraft_range=~26.3

## Tweak
ShortWallBanners.WALL_FLAG_Y_SCALE (0.6 = 1 block tall).
