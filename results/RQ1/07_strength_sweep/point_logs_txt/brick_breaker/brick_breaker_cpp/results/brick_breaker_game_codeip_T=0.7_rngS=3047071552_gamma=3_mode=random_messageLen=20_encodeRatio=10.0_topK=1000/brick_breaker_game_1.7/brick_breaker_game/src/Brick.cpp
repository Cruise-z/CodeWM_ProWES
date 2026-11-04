#include "Brick.h"

// Constructor implementation
Brick::Brick(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height), active_(true) {}

// Destroy the brick by marking it as inactive
void Brick::destroy() {
    active_ = false;
}

// Check if the brick is currently active
bool Brick::isActive() const {
    return active_;
}

// Set the position of the brick
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Get the x coordinate of the brick
float Brick::getX() const {
    return x_;
}

// Get the y coordinate of the brick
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