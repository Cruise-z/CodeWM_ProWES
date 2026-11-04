#include "Brick.h"

// Constructor implementation
Brick::Brick() : x_(0.0f), y_(0.0f), destroyed_(false) {}

// Constructor with specified position
Brick::Brick(float x, float y) : x_(x), y_(y), destroyed_(false) {}

// Destructor implementation
Brick::~Brick() = default;

// Set the brick's position
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Get the brick's x-coordinate position
float Brick::getX() const {
    return x_;
}

// Get the brick's y-coordinate position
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

// Check if the brick is destroyed
bool Brick::isDestroyed() const {
    return destroyed_;
}

// Mark the brick as destroyed
void Brick::destroy() {
    destroyed_ = true;
}