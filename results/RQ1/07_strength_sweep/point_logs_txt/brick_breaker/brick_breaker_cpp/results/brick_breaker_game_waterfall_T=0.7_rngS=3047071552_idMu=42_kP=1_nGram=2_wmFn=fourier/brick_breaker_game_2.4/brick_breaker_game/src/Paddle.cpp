#include "Paddle.h"

Paddle::Paddle() : x_(0.0f), y_(0.0f) {}

Paddle::~Paddle() = default;

void Paddle::moveLeft() {
    x_ -= 10.0f; // Move left by 10 units
}

void Paddle::moveRight() {
    x_ += 10.0f; // Move right by 10 units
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