#include "Ball.h"
#include <cmath>

Ball::Ball() : x_(0.0), y_(0.0), velocity_x_(2.0), velocity_y_(2.0) {}

void Ball::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
}

double Ball::getX() const {
    return x_;
}

double Ball::getY() const {
    return y_;
}

double Ball::getVelocityX() const {
    return velocity_x_;
}

double Ball::getVelocityY() const {
    return velocity_y_;
}

void Ball::setPosition(double x, double y) {
    x_ = x;
    y_ = y;
}

void Ball::setVelocity(double vx, double vy) {
    velocity_x_ = vx;
    velocity_y_ = vy;
}

void Ball::reset() {
    x_ = 0.0;
    y_ = 0.0;
    velocity_x_ = 2.0;
    velocity_y_ = 2.0;
}