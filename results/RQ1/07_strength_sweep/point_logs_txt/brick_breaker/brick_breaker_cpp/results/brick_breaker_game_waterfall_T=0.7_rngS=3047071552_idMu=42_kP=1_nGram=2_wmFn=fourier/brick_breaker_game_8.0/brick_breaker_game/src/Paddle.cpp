#include "Paddle.h"

// Constructor implementation
Paddle::Paddle() : x_(0.0f), y_(0.0f), width_(10.0f), height_(60.0f) {}

// Destructor implementation
Paddle::~Paddle() = default;

// Move the paddle up
void Paddle::moveUp() {
    y_ -= 10.0f;  // Move up by 10 units
}

// Move the paddle down
void Paddle::moveDown() {
    y_ += 10.0f;  // Move down by 10 units
}

// Get the current x position of the paddle
float Paddle::getX() const {
    return x_;
}

// Get the current y position of the paddle
float Paddle::getY() const {
    return y_;
}

// Set the position of the paddle
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Get the width of the paddle
float Paddle::getWidth() const {
    return width_;
}

// Get the height of the paddle
float Paddle::getHeight() const {
    return height_;
}