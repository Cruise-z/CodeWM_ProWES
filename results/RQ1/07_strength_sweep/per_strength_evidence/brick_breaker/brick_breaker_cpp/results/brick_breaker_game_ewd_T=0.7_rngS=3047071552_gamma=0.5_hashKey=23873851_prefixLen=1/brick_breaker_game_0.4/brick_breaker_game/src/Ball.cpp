#include "Ball.h"

Ball::Ball()
    : x_(400.0f),
      y_(300.0f),
      velocity_x_(kDefaultSpeed_),
      velocity_y_(kDefaultSpeed_) {}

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

float Ball::getVelocityX() const {
    return velocity_x_;
}

float Ball::getVelocityY() const {
    return velocity_y_;
}

void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

void Ball::setVelocity(float vx, float vy) {
    velocity_x_ = vx;
    velocity_y_ = vy;
}

void Ball::reverseVelocityX() {
    velocity_x_ = -velocity_x_;
}

void Ball::reverseVelocityY() {
    velocity_y_ = -velocity_y_;
}