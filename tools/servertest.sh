#!/bin/sh
# Starts the dev server (with a fresh world unless KEEP_WORLD=1), waits until it is up (hang watchdog), stops it and
# prints the errors of the log. Exit code 0 when the server started without errors of this mod.
cd "$(dirname "$0")/.." || exit 1
. tools/watchdog.sh
kill_dev() { pkill -f "$(pwd).*(loom-cache|net\.fabricmc)" 2>/dev/null; }
LOG=build/servertest.log
mkdir -p build run-server
echo "eula=true" > run-server/eula.txt
[ "$KEEP_WORLD" = 1 ] || rm -rf run-server/world
PORT=${PORT:-25565}   # PORT=25650 tools/...: another port when 25565 is taken
if lsof -iTCP:"$PORT" -sTCP:LISTEN >/dev/null 2>&1; then echo "PORT BUSY: $PORT"; exit 1; fi
printf 'online-mode=false\nspawn-protection=0\nserver-port=%s\n' "$PORT" > run-server/server.properties
./gradlew runServer --console=plain > "$LOG" 2>&1 &
wait_started "$LOG"
code=$?
sleep 5
kill_dev
sleep 3
grep -nE 'ERROR|Exception|Caused by|Crash|crash report' "$LOG" | grep -v 'Unable to load registered texture' | head -40
if [ $code = 0 ] && grep -q 'Done (' "$LOG" && ! grep -q 'Crash report\|crash report' "$LOG"; then
    echo "SERVER OK"
    exit 0
fi
echo "SERVER FAIL (code $code)"
exit 1
