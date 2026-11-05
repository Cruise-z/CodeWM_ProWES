#include "Brick.h"

// Constructor implementation
Brick::Brick(double startX, double startY, double brickWidth, double brickHeight)
    : x(startX), y(startY), width(brickWidth), height(brickHeight), destroyed(false) {}

// Destroy the brick
void Brick::destroy() {
    destroyed = true;
}

// Check if the brick is destroyed
bool Brick::isDestroyed() const {
    return destroyed;
}

// Set the position of the brick
void Brick::setPosition(double newX, double newY) {
    x = newX;
    y = newY;
}

// Get the current X position of the brick
double Brick::getX() const {
    return x;
}

// Get the current Y position of the brick
double Brick::getY() const {
    return y;
}

// Get the width of the brick
double Brick::getWidth() const {
    return width;
}

// Get the height of the brick
double Brick::getHeight() const {
    return height;
}