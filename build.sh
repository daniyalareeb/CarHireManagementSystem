#!/bin/bash

# Car Hire System Build Script
# This script compiles and runs the Car Hire Management System

echo "🚗 Car Hire Management System - Build Script"
echo "============================================="

# Create build directories
mkdir -p build/backend build/frontend

echo "📦 Building Backend (Console Application)..."
cd backend/src
javac -d ../../build/backend *.java
if [ $? -eq 0 ]; then
    echo "✅ Backend compiled successfully!"
else
    echo "❌ Backend compilation failed!"
    exit 1
fi

echo ""
echo "📦 Building Frontend (JavaFX Application)..."
cd ../../frontend/src
javac -d ../../build/frontend *.java
if [ $? -eq 0 ]; then
    echo "✅ Frontend compiled successfully!"
else
    echo "❌ Frontend compilation failed!"
    exit 1
fi

echo ""
echo "🎉 Build completed successfully!"
echo ""
echo "To run the applications:"
echo "  Console App:  cd build/backend && java MainMenu"
echo "  GUI App:      cd build/frontend && java CarHireGUI"
echo ""
echo "Or use the run scripts:"
echo "  ./run-console.sh  - Run console application"
echo "  ./run-gui.sh      - Run GUI application"
