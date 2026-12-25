#!/usr/bin/env bash
source "$(dirname "$0")/lib.sh"

launch
for _ in 1 2 3 4; do TAP_WAIT=1 tap "Roll Dice"; done
shot play "Adventure Tables"

# Play until there are enough coins for the first power.
for _ in $(seq 40); do TAP_WAIT=0.3 tap "Roll Dice"; done
tap "Powers"
shot powers "Extra Attempt"
tap "Badges"
shot badges "Badge Collection"
tap "History"
shot history "Best streak"

# The game goes on after a restart.
adb shell cmd uimode night yes
adb shell am force-stop "$PKG"
launch
shot dark "Roll Dice Quest"
