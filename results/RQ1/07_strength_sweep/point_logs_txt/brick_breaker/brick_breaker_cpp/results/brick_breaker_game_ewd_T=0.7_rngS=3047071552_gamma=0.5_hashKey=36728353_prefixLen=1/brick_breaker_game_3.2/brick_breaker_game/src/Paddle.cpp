#include "Paddle.h"

Paddle::Paddle()
    : x_(kDefaultX_),
      y_(kDefaultY_),
      width_(kDefaultWidth_),
      height_(kDefaultHeight_) {}

Paddle::~Paddle() = default;

void Paddle::move() {
    // Default movement - in a real game this would be controlled by user input
    // For now, we'll just keep it in place
}

void Paddle::moveLeft() {
    // Move paddle to the left
    x_ -= 5.0f;
}

void Paddle::moveRight() {
    // Move paddle to the right
    x_ += 5.0f;
}

float Paddle::getX() const {
    return x_;
}

float Paddle::getY() const {
    return y_;
}

void Paddle::setX(float x) {
    x_ = x;
}

void Paddle::setY(float y) {
    y_ = y;
}

float Paddle::getWidth() const {
    return width_;
}

float Paddle::getHeight() const {
    return height_;
}