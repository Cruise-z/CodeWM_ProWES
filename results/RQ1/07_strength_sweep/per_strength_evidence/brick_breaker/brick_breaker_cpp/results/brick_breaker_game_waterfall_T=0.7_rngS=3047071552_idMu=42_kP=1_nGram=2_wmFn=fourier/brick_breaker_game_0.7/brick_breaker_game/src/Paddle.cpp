#include "Paddle.h"

Paddle::Paddle()
    : x_(0.0f), 
      y_(0.0f) {}

Paddle::~Paddle() = default;

void Paddle::moveUp() {
    y_ -= 10.0f; // Move up by 10 pixels
}

void Paddle::moveDown() {
    y_ += 10.0f; // Move down by 10 pixels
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
    return WIDTH_;
}

float Paddle::getHeight() const {
    return HEIGHT_;
}