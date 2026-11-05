#include "Ball.h"

Ball::Ball()
    : x_(0.0f),
      y_(0.0f),
      velocity_x_(0.0f),
      velocity_y_(0.0f) {}

Ball::~Ball() = default;

void Ball::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
}

float Ball::getX() const {
    return x_;
}

float Ball::getY() const {
    return y_;
}

void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

float Ball::getVelocityX() const {
    return velocity_x_;
}

float Ball::getVelocityY() const {
    return velocity_y_;
}

void Ball::setVelocity(float vx, float vy) {
    velocity_x_ = vx;
    velocity_y_ = vy;
}

void Ball::reverseXVelocity() {
    velocity_x_ = -velocity_x_;
}

void Ball::reverseYVelocity() {
    velocity_y_ = -velocity_y_;
}