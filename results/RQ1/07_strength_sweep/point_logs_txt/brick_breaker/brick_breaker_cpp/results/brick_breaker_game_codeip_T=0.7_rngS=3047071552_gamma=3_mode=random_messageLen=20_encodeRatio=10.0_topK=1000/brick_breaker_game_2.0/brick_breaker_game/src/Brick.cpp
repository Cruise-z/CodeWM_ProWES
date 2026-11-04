#include "Brick.h"

// Constructor implementation
Brick::Brick(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(false) {}

// Destroy the brick
void Brick::destroy() {
    destroyed_ = true;
}

// Check if the brick is destroyed
bool Brick::isDestroyed() const {
    return destroyed_;
}

// Get the current X coordinate
int Brick::getX() const {
    return x_;
}

// Get the current Y coordinate
int Brick::getY() const {
    return y_;
}

// Get the width of the brick
int Brick::getWidth() const {
    return width_;
}

// Get the height of the brick
int Brick::getHeight() const {
    return height_;
}

// Set the X coordinate
void Brick::setX(int x) {
    x_ = x;
}

// Set the Y coordinate
void Brick::setY(int y) {
    y_ = y;
}