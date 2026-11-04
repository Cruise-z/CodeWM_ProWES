#include "Paddle.h"

Paddle::Paddle() 
    : x_(350.0f), 
      y_(550.0f), 
      width_(100.0f), 
      height_(20.0f), 
      velocity_x_(5.0f) {}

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

void Paddle::setVelocityX(float vx) {
    velocity_x_ = vx;
}

void Paddle::move() {
    x_ += velocity_x_;
}