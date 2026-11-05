#include "Brick.h"

// Constructor with default position and status
Brick::Brick()
    : x_(200.0f)
    , y_(100.0f)
    , width_(50.0f)
    , height_(20.0f)
    , destroyed_(false) {}

// Destroy the brick
void Brick::destroy() {
    destroyed_ = true;
}

// Check if the brick is destroyed
bool Brick::isDestroyed() const {
    return destroyed_;
}

// Get the current x position of the brick
float Brick::getX() const {
    return x_;
}

// Get the current y position of the brick
float Brick::getY() const {
    return y_;
}

// Set the position of the brick
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Get the width of the brick
float Brick::getWidth() const {
    return width_;
}

// Get the height of the brick
float Brick::getHeight() const {
    return height_;
}