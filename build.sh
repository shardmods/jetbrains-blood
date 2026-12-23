#!/bin/sh
set -eu
cd "$(dirname "$0")"
version=253.33813.136
base=https://www.jetbrains.com/intellij-repository/releases/com/jetbrains/intellij
mkdir -p build/deps build/classes build/Blood/lib
fetch() {
    name=${1##*/}
    dest=build/deps/$name.jar
    curl -fsSL "$base/$1/$version/$name-$version.jar" -o "$dest"
    echo "$2  $dest" | sha256sum -c -
}
fetch platform/extensions dadf62706ec0b6048879ce4055d63bbfcf35c30ccb10e82fb917afc0d63c4735
fetch textmate/textmate ede9f9155c16ba4191c657d3cb0885704fb75e4eed24cca0f263db793eabca56
javac --release 21 -cp 'build/deps/*' -d build/classes src/*.java
jar cf build/Blood/lib/blood.jar META-INF/plugin.xml -C build/classes .
cp -R bundle build/Blood/
cp LICENSE build/Blood/
(cd build && zip -qr -FS Blood.zip Blood)
