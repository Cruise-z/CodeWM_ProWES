#include "Paddle.h"

Paddle::Paddle(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height), velocity_x_(0.0f) {}

void Paddle::move() {
    x_ += velocity_x_;
}

void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

void Paddle::setVelocity(float vx) {
    velocity_x_ = vx;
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

float Paddle::getVelocityX() const {
    return velocity_x_;
}