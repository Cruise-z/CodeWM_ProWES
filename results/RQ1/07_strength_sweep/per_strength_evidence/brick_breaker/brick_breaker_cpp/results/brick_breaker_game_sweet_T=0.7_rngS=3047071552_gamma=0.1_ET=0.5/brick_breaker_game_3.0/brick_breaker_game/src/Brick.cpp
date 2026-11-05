#include "Brick.h"

// Constructor implementation
Brick::Brick(float x, float y) : x_(x), y_(y), is_destroyed_(false) {}

// Destructor implementation
Brick::~Brick() = default;

// Check if the brick is destroyed
bool Brick::isDestroyed() const {
    return is_destroyed_;
}

// Destroy the brick
void Brick::destroy() {
    is_destroyed_ = true;
}

// Set the brick's position
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Get the brick's current x-position
float Brick::getX() const {
    return x_;
}

// Get the brick's current y-position
float Brick::getY() const {
    return y_;
}

// Get the brick's width
float Brick::getWidth() const {
    return kWidth;
}

// Get the brick's height
float Brick::getHeight() const {
    return kHeight;
}

// Static member definitions
const float Brick::kWidth = 80.0f;
const float Brick::kHeight = 30.0f;