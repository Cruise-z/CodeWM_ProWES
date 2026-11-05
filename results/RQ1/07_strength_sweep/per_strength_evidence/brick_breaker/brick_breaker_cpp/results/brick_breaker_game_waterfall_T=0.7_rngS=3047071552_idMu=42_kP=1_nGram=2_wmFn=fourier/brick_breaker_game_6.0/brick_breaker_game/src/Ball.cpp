#include "Ball.h"

Ball::Ball() : x_(400.0f), y_(300.0f), dx_(2.0f), dy_(-2.0f), speed_(2.0f) {}

void Ball::move() {
    x_ += dx_ * speed_;
    y_ += dy_ * speed_;
}

void Ball::reset() {
    x_ = 400.0f;
    y_ = 300.0f;
    dx_ = 2.0f;
    dy_ = -2.0f;
}

float Ball::get_x() const {
    return x_;
}

float Ball::get_y() const {
    return y_;
}

float Ball::get_radius() const {
    return 10.0f; // Assuming a fixed radius for the ball
}

void Ball::set_position(float x, float y) {
    x_ = x;
    y_ = y;
}

void Ball::set_velocity(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}