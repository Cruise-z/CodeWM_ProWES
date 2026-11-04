#include "Ball.h"

Ball::Ball()
    : x_(0.0f),
      y_(0.0f),
      dx_(0.0f),
      dy_(0.0f) {}

Ball::~Ball() = default;

void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

float Ball::getX() const {
    return x_;
}

float Ball::getY() const {
    return y_;
}

void Ball::setVelocity(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}

float Ball::getVelocityX() const {
    return dx_;
}

float Ball::getVelocityY() const {
    return dy_;
}

void Ball::reverseXVelocity() {
    dx_ = -dx_;
}

void Ball::reverseYVelocity() {
    dy_ = -dy_;
}