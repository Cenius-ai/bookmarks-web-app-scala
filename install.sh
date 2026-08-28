#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"

echo "=== Bookmarks: Install ==="

# ── Download Hanken Grotesk font files ──
FONTS_DIR="src/main/resources/web/fonts"
mkdir -p "$FONTS_DIR"

if [ ! -f "$FONTS_DIR/hanken-grotesk-400.woff2" ]; then
  echo "[fonts] Downloading Hanken Grotesk..."
  FONT_CSS=$(curl -sS "https://fonts.googleapis.com/css2?family=Hanken+Grotesk:wght@400;500;700" 2>/dev/null || true)
  if [ -n "$FONT_CSS" ]; then
    URLS=$(echo "$FONT_CSS" | grep -oP 'url\(\K[^)]+' || true)
    WEIGHT=400
    for url in $URLS; do
      FNAME="hanken-grotesk-${WEIGHT}.woff2"
      echo "[fonts]  -> $FNAME"
      curl -sSL -o "$FONTS_DIR/$FNAME" "$url" 2>/dev/null || echo "[fonts]  (download failed, will use fallback)"
      case $WEIGHT in
        400) WEIGHT=500 ;;
        500) WEIGHT=700 ;;
      esac
    done
    echo "[fonts] Done."
  else
    echo "[fonts] Could not reach Google Fonts; system fallback will be used."
  fi
else
  echo "[fonts] Font files already present."
fi

# ── Compile ──
echo "[sbt] Compiling project (this may take a while on first run)..."
sbt -Dsbt.log.noformat=true -batch compile

echo ""
echo "=== Install complete ==="
echo "Run: sbt run"
