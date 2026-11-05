#include "Paddle.h"

Paddle::Paddle()
    : x_(0.0f),
      y_(0.0f),
      width_(10.0f),
      height_(50.0f),
      dx_(0.0f) {}

Paddle::~Paddle() = default;

void Paddle::move() {
    x_ += dx_;
}

void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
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

void Paddle::setVelocity(float dx) {
    dx_ = dx;
}

float Paddle::getVelocityX() const {
    return dx_;
}

void Paddle::moveUp() {
    y_ -= 5.0f;
}

void Paddle::moveDown() {
    y_ += 5.0f;
}