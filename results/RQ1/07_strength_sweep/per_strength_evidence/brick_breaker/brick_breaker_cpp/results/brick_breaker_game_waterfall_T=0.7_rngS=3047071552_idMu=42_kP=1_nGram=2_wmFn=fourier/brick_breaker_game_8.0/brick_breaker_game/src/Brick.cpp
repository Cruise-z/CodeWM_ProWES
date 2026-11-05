#include "Brick.h"

// Constructor implementation with default values
Brick::Brick() 
    : x_(0.0f), y_(0.0f), width_(50.0f), height_(20.0f), destroyed_(false) {}

// Constructor implementation with specified position and size
Brick::Brick(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(false) {}

// Destructor implementation
Brick::~Brick() = default;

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

// Check if the brick is destroyed
bool Brick::isDestroyed() const {
    return destroyed_;
}

// Destroy the brick
void Brick::destroy() {
    destroyed_ = true;
}