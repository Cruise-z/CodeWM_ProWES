#include "Paddle.h"

Paddle::Paddle()
    : x_(0.0f),
      y_(0.0f),
      width_(20.0f),
      height_(100.0f) {}

Paddle::~Paddle() = default;

void Paddle::moveUp() {
    y_ -= 10.0f;
}

void Paddle::moveDown() {
    y_ += 10.0f;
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