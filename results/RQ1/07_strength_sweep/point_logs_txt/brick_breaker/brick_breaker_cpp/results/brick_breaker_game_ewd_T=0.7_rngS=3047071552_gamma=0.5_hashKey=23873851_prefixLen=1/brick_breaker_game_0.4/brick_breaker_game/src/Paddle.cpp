#include "Paddle.h"

Paddle::Paddle()
    : x_(360.0f),
      y_(550.0f),
      width_(kDefaultWidth_),
      height_(kDefaultHeight_) {}

Paddle::~Paddle() = default;

void Paddle::moveLeft() {
    x_ -= kMoveStep_;
}

void Paddle::moveRight() {
    x_ += kMoveStep_;
}

float Paddle::getX() const {
    return x_;
}

float Paddle::getY() const {
    return y_;
}

float Paddle::getWidth() const {
    return width_;
}

float Paddle::getHeight() const {
    return height_;
}

void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

void Paddle::setSize(float width, float height) {
    width_ = width;
    height_ = height;
}