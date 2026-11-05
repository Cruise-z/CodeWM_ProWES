#include "Paddle.h"

// Constructor implementation
Paddle::Paddle() : x_(0.0f), y_(0.0f) {}

// Destructor implementation
Paddle::~Paddle() = default;

// Move the paddle up
void Paddle::moveUp() {
    y_ -= 5.0f;  // Move up by 5 units
}

// Move the paddle down
void Paddle::moveDown() {
    y_ += 5.0f;  // Move down by 5 units
}

// Set the paddle's position
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Get the paddle's x-coordinate position
float Paddle::getX() const {
    return x_;
}

// Get the paddle's y-coordinate position
float Paddle::getY() const {
    return y_;
}

// Get the paddle's width
float Paddle::getWidth() const {
    return WIDTH_;
}

// Get the paddle's height
float Paddle::getHeight() const {
    return HEIGHT_;
}