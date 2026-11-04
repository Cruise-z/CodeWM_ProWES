#include "Ball.h"

Ball::Ball(float x, float y, float dx, float dy, float radius)
    : x_(x), y_(y), dx_(dx), dy_(dy), radius_(radius) {}

void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

void Ball::setVelocity(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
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

float Ball::getVelocityX() const {
    return dx_;
}

float Ball::getVelocityY() const {
    return dy_;
}