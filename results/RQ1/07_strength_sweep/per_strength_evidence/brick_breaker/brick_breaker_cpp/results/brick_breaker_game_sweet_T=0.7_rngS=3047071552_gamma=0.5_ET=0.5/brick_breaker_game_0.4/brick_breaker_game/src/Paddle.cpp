#include "Paddle.h"
#include <utility>

// Constructor implementation
Paddle::Paddle()
    : x_(0.0f), y_(0.0f), width_(100.0f), height_(20.0f), speed_(5.0f) {}

// Move the paddle to the left
void Paddle::moveLeft() {
    x_ -= speed_;
}

// Move the paddle to the right
void Paddle::moveRight() {
    x_ += speed_;
}

// Set the position of the paddle
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Get the current position of the paddle
std::pair<float, float> Paddle::getPosition() const {
    return std::make_pair(x_, y_);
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