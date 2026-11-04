#include "Brick.h"

// Default constructor
Brick::Brick() 
    : x_(0.0f), y_(0.0f), width_(80.0f), height_(30.0f), destroyed_(false) {}

// Parameterized constructor
Brick::Brick(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(false) {}

// Getters
float Brick::getX() const {
    return x_;
}

float Brick::getY() const {
    return y_;
}

float Brick::getWidth() const {
    return width_;
}

float Brick::getHeight() const {
    return height_;
}

// Check if the brick is destroyed
bool Brick::isDestroyed() const {
    return destroyed_;
}

// Setters
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Destroy the brick
void Brick::destroy() {
    destroyed_ = true;
}

// Restore the brick to undestroyed state
void Brick::restore() {
    destroyed_ = false;
}