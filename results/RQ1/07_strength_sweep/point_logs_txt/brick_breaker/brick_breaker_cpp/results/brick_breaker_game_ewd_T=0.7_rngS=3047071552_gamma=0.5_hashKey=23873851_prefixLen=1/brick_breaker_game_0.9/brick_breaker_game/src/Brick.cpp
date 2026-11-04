#include "Brick.h"

// Constructor implementation
Brick::Brick(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(false) {}

// Check if the brick is destroyed
bool Brick::isDestroyed() const {
    return destroyed_;
}

// Destroy the brick
void Brick::destroy() {
    destroyed_ = true;
}

// Get the current x coordinate
float Brick::getX() const {
    return x_;
}

// Get the current y coordinate
float Brick::getY() const {
    return y_;
}

// Get the width of the brick
float Brick::getWidth() const {
    return width_;
}

// Get the height of the brick
float Brick::getHeight() const {
    return height_;
}

// Set the x coordinate
void Brick::setX(float x) {
    x_ = x;
}

// Set the y coordinate
void Brick::setY(float y) {
    y_ = y;
}