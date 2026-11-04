#include "Ball.h"

Ball::Ball(float x, float y, float dx, float dy)
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

float Ball::get_x() const {
    return x_;
}

float Ball::get_y() const {
    return y_;
}

float Ball::get_dx() const {
    return dx_;
}

float Ball::get_dy() const {
    return dy_;
}

void Ball::set_dx(float dx) {
    dx_ = dx;
}

void Ball::set_dy(float dy) {
    dy_ = dy;
}