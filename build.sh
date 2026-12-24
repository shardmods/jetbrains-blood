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
fetch platform/ide ac777cc7f58fd5fae542b2b00543781455543af2b29105e44393cbaaf0c983bc
fetch platform/editor-ui 60631239a7758d167b4f65f30be1626863baacbe4abfd63495c5113b381fb283
fetch platform/core ab733c7655de8640535255741aaa5052caa26c3b80a149f9a70ee53cbf6f9ee3
fetch platform/util 4d11aee51177c13a55484101db5935b4affdb2c4cb0e26b3172a05c215301d21
lsp_version=0.31.0
curl -fsSL "https://github.com/redhat-developer/lsp4ij/releases/download/$lsp_version/lsp4ij-$lsp_version.zip" -o build/lsp4ij.zip
echo "e400988e7453c04ad709fec90a1964c6e2f9ed6d508aff7f348af619aac35747  build/lsp4ij.zip" | sha256sum -c -
unzip -p build/lsp4ij.zip "lsp4ij/lib/lsp4ij-$lsp_version.jar" > build/deps/lsp4ij.jar
javac --release 21 -cp 'build/deps/*' -d build/classes src/*.java
jar cf build/Blood/lib/blood.jar META-INF/*.xml -C build/classes .
cp -R bundle build/Blood/
cp -R tools build/Blood/
cp LICENSE build/Blood/
(cd build && zip -qr -FS Blood.zip Blood)
