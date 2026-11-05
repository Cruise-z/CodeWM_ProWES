#include "Ball.h"

Ball::Ball(float x, float y, float dx, float dy)
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

float Ball::getX() const {
    return x_;
}

float Ball::getY() const {
    return y_;
}

float Ball::getDX() const {
    return dx_;
}

float Ball::getDY() const {
    return dy_;
}

void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

void Ball::setVelocity(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}

void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}