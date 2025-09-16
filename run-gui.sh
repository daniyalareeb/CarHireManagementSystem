#!/bin/bash

# Run JavaFX GUI Application
echo "🚗 Starting Car Hire System - GUI Application"
echo "=============================================="

# Check if build exists
if [ ! -d "build/frontend" ]; then
    echo "❌ Frontend not built. Please run ./build.sh first"
    exit 1
fi

# Run the GUI application
cd build/frontend
java CarHireGUI
