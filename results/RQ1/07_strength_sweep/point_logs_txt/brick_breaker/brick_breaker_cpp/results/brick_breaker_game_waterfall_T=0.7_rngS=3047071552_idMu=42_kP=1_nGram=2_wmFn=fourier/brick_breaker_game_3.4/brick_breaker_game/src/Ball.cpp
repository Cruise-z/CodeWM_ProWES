#include "Ball.h"
#include <cmath>

const float kDefaultBallRadius = 10.0f;
const float kDefaultBallSpeed = 2.0f;

Ball::Ball() : x_(0.0f), y_(0.0f), dx_(kDefaultBallSpeed), dy_(kDefaultBallSpeed), speed_(kDefaultBallSpeed) {}

void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

void Ball::reset() {
    x_ = 0.0f;
    y_ = 0.0f;
    dx_ = speed_;
    dy_ = speed_;
}

float Ball::get_x() const {
    return x_;
}

float Ball::get_y() const {
    return y_;
}

float Ball::get_radius() const {
    return kDefaultBallRadius;
}

void Ball::set_position(float x, float y) {
    x_ = x;
    y_ = y;
}

void Ball::set_velocity(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}