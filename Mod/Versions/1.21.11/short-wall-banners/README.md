# Short Wall Banners (Fabric 1.21.11)

Wall-mounted banners render ~1 block tall instead of ~1.67. Ground banners, banner items,
the loom preview and shields are untouched. Client-side only (works on any server).

## Build
Needs JDK 21. In this folder:

    gradle wrapper --gradle-version 9.2.1   # once, if you have no wrapper
    ./gradlew build

Jar: build/libs/short-wall-banners-1.0.0.jar -> drop in mods/ with Fabric Loader 0.18.1+.
No Fabric API needed.

## Tweak
ShortWallBanners.WALL_FLAG_Y_SCALE (0.6 = 1 block tall).
