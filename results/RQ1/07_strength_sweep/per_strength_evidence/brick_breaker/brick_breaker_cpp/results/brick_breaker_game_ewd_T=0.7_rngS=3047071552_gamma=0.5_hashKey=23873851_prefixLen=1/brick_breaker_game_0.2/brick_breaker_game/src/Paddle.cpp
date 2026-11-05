#include "Paddle.h"

Paddle::Paddle() 
    : x_(350.0f), 
      y_(550.0f), 
      width_(100.0f), 
      height_(20.0f),
      speed_(5.0f) {}

Paddle::Paddle(float x, float y, float width, float height)
    : x_(x), 
      y_(y), 
      width_(width), 
      height_(height),
      speed_(5.0f) {}

Paddle::~Paddle() = default;

void Paddle::moveLeft() {
    x_ -= speed_;
}

void Paddle::moveRight() {
    x_ += speed_;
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