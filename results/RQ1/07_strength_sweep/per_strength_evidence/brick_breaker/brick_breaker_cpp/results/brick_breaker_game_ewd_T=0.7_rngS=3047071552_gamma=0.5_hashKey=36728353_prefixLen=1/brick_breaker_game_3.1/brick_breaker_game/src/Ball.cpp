#include "Ball.h"

Ball::Ball()
    : x_(0.0f),
      y_(0.0f),
      vx_(0.0f),
      vy_(0.0f) {}

Ball::~Ball() = default;

void Ball::move() {
    x_ += vx_;
    y_ += vy_;
}

float Ball::getX() const {
    return x_;
}

float Ball::getY() const {
    return y_;
}

float Ball::getVelocityX() const {
    return vx_;
}

float Ball::getVelocityY() const {
    return vy_;
}

void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

void Ball::setVelocity(float vx, float vy) {
    vx_ = vx;
    vy_ = vy;
}

void Ball::reverseXVelocity() {
    vx_ = -vx_;
}

void Ball::reverseYVelocity() {
    vy_ = -vy_;
}