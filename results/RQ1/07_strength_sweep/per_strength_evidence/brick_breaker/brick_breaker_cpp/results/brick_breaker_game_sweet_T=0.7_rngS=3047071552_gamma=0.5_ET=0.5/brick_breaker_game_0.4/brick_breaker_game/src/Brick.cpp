#include "Brick.h"
#include <utility>

// Constructor implementation
Brick::Brick()
    : x_(0.0f), y_(0.0f), width_(50.0f), height_(20.0f), destroyed_(false) {}

// Set the position of the brick
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Set the dimensions of the brick
void Brick::setDimensions(float width, float height) {
    width_ = width;
    height_ = height;
}

// Set the destroyed status of the brick
void Brick::setDestroyed(bool destroyed) {
    destroyed_ = destroyed;
}

// Get the current position of the brick
std::pair<float, float> Brick::getPosition() const {
    return std::make_pair(x_, y_);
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