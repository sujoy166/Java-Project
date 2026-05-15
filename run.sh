#!/bin/bash
# GlowShop - Quick Start Script
# This script compiles and runs the GlowShop application

PROJECT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
BIN_DIR="$PROJECT_DIR/bin"
SRC_DIR="$PROJECT_DIR/src"

echo "╔════════════════════════════════════════╗"
echo "║          GLOWSHOP - QUICK START        ║"
echo "╚════════════════════════════════════════╝"
echo ""

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "❌ ERROR: Java is not installed or not in PATH"
    echo "Please install Java 17 or later"
    exit 1
fi

# Display Java version
echo "✓ Java found:"
java -version 2>&1 | head -1
echo ""

# Create bin directory if it doesn't exist
if [ ! -d "$BIN_DIR" ]; then
    echo "📁 Creating bin directory..."
    mkdir -p "$BIN_DIR"
fi

# Compile the project
echo "🔨 Compiling GlowShop..."
javac -d "$BIN_DIR" -sourcepath "$SRC_DIR" \
    "$SRC_DIR/util/UIConstants.java" \
    "$SRC_DIR/model/Product.java" \
    "$SRC_DIR/model/Cart.java" \
    "$SRC_DIR/model/User.java" \
    "$SRC_DIR/dao/ProductDAO.java" \
    "$SRC_DIR/dao/UserDAO.java" \
    "$SRC_DIR/view"/*.java \
    "$SRC_DIR/Main.java" 2>&1

# Check if compilation was successful
if [ $? -eq 0 ]; then
    echo "✓ Compilation successful!"
    echo ""
    
    # Count compiled classes
    CLASS_COUNT=$(find "$BIN_DIR" -name "*.class" | wc -l)
    echo "✓ Compiled $CLASS_COUNT classes"
    echo ""
    
    # Run the application
    echo "🚀 Launching GlowShop..."
    echo ""
    echo "═══════════════════════════════════════════════════"
    echo "     DEMO CREDENTIALS"
    echo "═══════════════════════════════════════════════════"
    echo "  Customer Login:"
    echo "    Username: user"
    echo "    Password: 1234"
    echo ""
    echo "  Admin Login:"
    echo "    Username: admin"
    echo "    Password: admin123"
    echo "═══════════════════════════════════════════════════"
    echo ""
    
    java -cp "$BIN_DIR" Main
else
    echo "❌ Compilation failed!"
    echo "Please check the error messages above."
    exit 1
fi
