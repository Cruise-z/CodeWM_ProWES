#include "Ball.h"

Ball::Ball(float x, float y, float radius)
    : x_(x), y_(y), velocity_x_(0.0f), velocity_y_(0.0f), radius_(radius) {}

void Ball::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
}

void Ball::changeDirectionX() {
    velocity_x_ = -velocity_x_;
}

void Ball::changeDirectionY() {
    velocity_y_ = -velocity_y_;
}

float Ball::getX() const {
    return x_;
}

float Ball::getY() const {
    return y_;
}

float Ball::getRadius() const {
    return radius_;
}

void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

void Ball::setVelocity(float vx, float vy) {
    velocity_x_ = vx;
    velocity_y_ = vy;
}