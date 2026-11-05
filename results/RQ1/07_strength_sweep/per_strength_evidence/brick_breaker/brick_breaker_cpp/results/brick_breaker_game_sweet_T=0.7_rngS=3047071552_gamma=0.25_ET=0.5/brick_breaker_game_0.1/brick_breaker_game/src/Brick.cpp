#include "Brick.h"

// Constructor implementation
Brick::Brick(float x, float y)
    : x_(x), y_(y), destroyed_(false) {}

// Destructor implementation
Brick::~Brick() = default;

// Check if the brick is destroyed
bool Brick::isDestroyed() const {
    return destroyed_;
}

// Destroy the brick
void Brick::destroy() {
    destroyed_ = true;
}

// Get the brick's x position
float Brick::getX() const {
    return x_;
}

// Get the brick's y position
float Brick::getY() const {
    return y_;
}

// Get the brick's width
float Brick::getWidth() const {
    return WIDTH_;
}

// Get the brick's height
float Brick::getHeight() const {
    return HEIGHT_;
}