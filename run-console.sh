#!/bin/bash

# Run Console Application
echo "🚗 Starting Car Hire System - Console Application"
echo "=================================================="

# Check if build exists
if [ ! -d "build/backend" ]; then
    echo "❌ Backend not built. Please run ./build.sh first"
    exit 1
fi

# Run the console application
cd build/backend
java MainMenu
