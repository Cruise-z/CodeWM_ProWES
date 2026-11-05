#include "Paddle.h"

// Constructor implementation
Paddle::Paddle() : x_(0.0f), y_(0.0f), width_(20.0f), height_(100.0f), speed_(5.0f) {}

// Destructor implementation
Paddle::~Paddle() = default;

// Move the paddle up
void Paddle::moveUp() {
    y_ -= speed_;
}

// Move the paddle down
void Paddle::moveDown() {
    y_ += speed_;
}

// Get the current X position of the paddle
float Paddle::getX() const {
    return x_;
}

// Get the current Y position of the paddle
float Paddle::getY() const {
    return y_;
}

// Get the width of the paddle
float Paddle::getWidth() const {
    return width_;
}

// Get the height of the paddle
float Paddle::getHeight() const {
    return height_;
}

// Set the position of the paddle
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}