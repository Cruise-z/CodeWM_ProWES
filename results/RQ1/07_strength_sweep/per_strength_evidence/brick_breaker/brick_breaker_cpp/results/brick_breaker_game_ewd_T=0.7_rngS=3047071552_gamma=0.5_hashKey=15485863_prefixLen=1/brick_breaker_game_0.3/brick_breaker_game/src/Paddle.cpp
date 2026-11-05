#include "Paddle.h"

// Constructor implementation
Paddle::Paddle()
    : x_(350.0f),
      y_(550.0f),
      width_(100.0f),
      height_(20.0f),
      speed_(5.0f) {}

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

// Move the paddle left
void Paddle::moveLeft() {
    x_ -= speed_;
}

// Move the paddle right
void Paddle::moveRight() {
    x_ += speed_;
}

// Get the paddle's speed
float Paddle::getSpeed() const {
    return speed_;
}

// Set the paddle's speed
void Paddle::setSpeed(float speed) {
    speed_ = speed;
}