#include "Paddle.h"

// Constructor implementation
Paddle::Paddle()
    : x_(0.0f), y_(0.0f), width_(0.0f), height_(0.0f), speed_(0.0f) {}

// Move the paddle (simplified movement for this example)
void Paddle::move() {
    // In a real implementation, this would respond to user input
    // For this example, we'll just move it horizontally
    x_ += speed_;
}

// Set the position of the paddle
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Set the size of the paddle
void Paddle::setSize(float width, float height) {
    width_ = width;
    height_ = height;
}

// Set the speed of the paddle
void Paddle::setSpeed(float speed) {
    speed_ = speed;
}

// Get the X position of the paddle
float Paddle::getPositionX() const {
    return x_;
}

// Get the Y position of the paddle
float Paddle::getPositionY() const {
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

// Get the speed of the paddle
float Paddle::getSpeed() const {
    return speed_;
}