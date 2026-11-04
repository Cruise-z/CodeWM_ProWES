#include "Paddle.h"
#include <algorithm>

Paddle::Paddle()
    : x_(360.0f),
      y_(550.0f),
      width_(kDefaultWidth_),
      height_(kDefaultHeight_) {}

Paddle::~Paddle() = default;

void Paddle::moveLeft() {
    x_ -= kSpeed_;
    // Keep paddle within left boundary
    x_ = std::max(0.0f, x_);
}

void Paddle::moveRight() {
    x_ += kSpeed_;
    // Keep paddle within right boundary
    x_ = std::min(x_, 800.0f - width_);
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

void Paddle::setWidth(float width) {
    width_ = width;
}

void Paddle::setHeight(float height) {
    height_ = height;
}