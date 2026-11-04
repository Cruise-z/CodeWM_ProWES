#include "Ball.h"
#include <cmath>

Ball::Ball(float x, float y) 
    : x_(x), 
      y_(y), 
      dx_(kDefaultSpeed), 
      dy_(kDefaultSpeed), 
      speed_(kDefaultSpeed),
      radius_(kDefaultRadius) {}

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
    return radius_;
}

void Ball::set_position(float x, float y) {
    x_ = x;
    y_ = y;
}

void Ball::set_velocity(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}

void Ball::set_speed(float speed) {
    speed_ = speed;
}