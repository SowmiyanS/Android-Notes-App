#!/bin/bash

echo "Building the Debug App:"
echo "gradle assembleDebug"
gradle assembleDebug
echo "Build Successfull!!"
echo "---------------------------------------------"
echo "Install Build app:"
echo "adb install app/build/outputs/apk/debug/app-debug.apk"
adb install app/build/outputs/apk/debug/app-debug.apk
echo "Install Successfull!"
echo "---------------------------------------------"
sleep 3
echo "Launch Build app:"
echo "adb shell am start -n com.example.notes/.MainActivity"
adb shell am start -n com.example.notes/.MainActivity
echo "Launch Successfull!"
echo "---------------------------------------------"
sleep 2
echo "Listen to logs:"
echo "adb logcat"
adb logcat
echo "Exiting logs..."
echo "---------------------------------------------"
