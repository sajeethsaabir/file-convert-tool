#!/usr/bin/env bash
set -euo pipefail

VERSION="${1:-0.1.4.1}"
APP="convertor-tool"
JAR="target/${APP}-${VERSION}.jar"
APPDIR="AppDir"

if [ ! -f "$JAR" ]; then
  echo "JAR not found: $JAR (run mvn package first)" >&2
  exit 1
fi

rm -rf "$APPDIR"
mkdir -p "$APPDIR/usr/bin" "$APPDIR/usr/share/applications" "$APPDIR/usr/share/icons/hicolor/scalable/apps"

cp "$JAR" "$APPDIR/usr/bin/${APP}.jar"

cat > "$APPDIR/usr/bin/${APP}" <<'EOF'
#!/bin/sh
exec java -jar "$(dirname "$0")/convertor-tool.jar" "$@"
EOF
chmod +x "$APPDIR/usr/bin/${APP}"

cp flatpak-pkg/com.convertor.ConvertorTool.desktop "$APPDIR/${APP}.desktop" 2>/dev/null || true
cp flatpak-pkg/com.convertor.ConvertorTool.svg "$APPDIR/${APP}.svg" 2>/dev/null || true
cp "$APPDIR/${APP}.desktop" "$APPDIR/usr/share/applications/" 2>/dev/null || true
cp "$APPDIR/${APP}.svg" "$APPDIR/usr/share/icons/hicolor/scalable/apps/" 2>/dev/null || true

# Ensure a desktop entry exists
if [ ! -f "$APPDIR/${APP}.desktop" ]; then
  cat > "$APPDIR/${APP}.desktop" <<EOF
[Desktop Entry]
Name=Document Convertor Tool
Exec=${APP}
Icon=${APP}
Type=Application
Categories=Utility;
EOF
fi

# Download appimagetool if needed
if ! command -v appimagetool >/dev/null 2>&1; then
  ARCH="$(uname -m)"
  wget -q "https://github.com/AppImage/AppImageKit/releases/download/continuous/appimagetool-${ARCH}.AppImage" -O /tmp/appimagetool
  chmod +x /tmp/appimagetool
  APPIMAGETOOL=/tmp/appimagetool
else
  APPIMAGETOOL=appimagetool
fi

ARCH="$(uname -m)" APPIMAGETOOL_ARCH="$ARCH" APPIMAGE_EXTRACT_AND_RUN=1 "$APPIMAGETOOL" "$APPDIR" "${APP}-${VERSION}-${ARCH}.AppImage"

echo "Built ${APP}-${VERSION}-${ARCH}.AppImage"