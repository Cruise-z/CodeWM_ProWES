#include "Paddle.h"

// Constructor implementation
Paddle::Paddle()
    : x_(350),
      y_(550),
      width_(100),
      height_(20),
      speed_(5) {}

// Move the paddle to the left
void Paddle::moveLeft() {
    x_ -= speed_;
}

// Move the paddle to the right
void Paddle::moveRight() {
    x_ += speed_;
}

// Set the position of the paddle
void Paddle::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

// Get the current X position of the paddle
int Paddle::getPositionX() const {
    return x_;
}

// Get the current Y position of the paddle
int Paddle::getPositionY() const {
    return y_;
}

// Get the width of the paddle
int Paddle::getWidth() const {
    return width_;
}

// Get the height of the paddle
int Paddle::getHeight() const {
    return height_;
}

// Get the speed of the paddle
int Paddle::getSpeed() const {
    return speed_;
}