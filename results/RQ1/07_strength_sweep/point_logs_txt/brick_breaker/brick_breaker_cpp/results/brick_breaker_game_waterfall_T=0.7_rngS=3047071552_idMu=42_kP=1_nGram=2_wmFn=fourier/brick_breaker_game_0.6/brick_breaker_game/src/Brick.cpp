#include "Brick.h"

// Constructor implementation
Brick::Brick() : x_(0.0f), y_(0.0f), width_(50.0f), height_(20.0f), destroyed_(false) {}

// Destructor implementation
Brick::~Brick() = default;

// Get the current X position of the brick
float Brick::getX() const {
    return x_;
}

// Get the current Y position of the brick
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

// Set the position of the brick
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Check if the brick is destroyed
bool Brick::isDestroyed() const {
    return destroyed_;
}

// Mark the brick as destroyed
void Brick::destroy() {
    destroyed_ = true;
}