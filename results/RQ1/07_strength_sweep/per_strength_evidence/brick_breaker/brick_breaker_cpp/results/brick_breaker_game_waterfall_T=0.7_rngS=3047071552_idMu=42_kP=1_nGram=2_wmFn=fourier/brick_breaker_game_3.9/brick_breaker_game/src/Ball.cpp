#include "Ball.h"
#include <cmath>

const float Ball::kDefaultRadius = 10.0f;
const float Ball::kDefaultSpeed = 2.0f;

Ball::Ball()
    : x_(0.0f),
      y_(0.0f),
      dx_(kDefaultSpeed),
      dy_(kDefaultSpeed),
      speed_(kDefaultSpeed) {}

void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

void Ball::reset() {
    x_ = 0.0f;
    y_ = 0.0f;
    dx_ = kDefaultSpeed;
    dy_ = kDefaultSpeed;
}

float Ball::get_x() const {
    return x_;
}

float Ball::get_y() const {
    return y_;
}

float Ball::get_radius() const {
    return kDefaultRadius;
}

void Ball::set_position(float x, float y) {
    x_ = x;
    y_ = y;
}

void Ball::set_velocity(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}