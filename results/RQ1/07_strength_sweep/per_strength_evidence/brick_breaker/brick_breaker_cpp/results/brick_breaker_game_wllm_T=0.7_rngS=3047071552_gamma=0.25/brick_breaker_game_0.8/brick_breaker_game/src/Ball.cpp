#include "Ball.h"

Ball::Ball(float x, float y, float dx, float dy, float speed)
    : x_(x), y_(y), dx_(dx), dy_(dy), speed_(speed) {}

void Ball::move() {
    x_ += dx_ * speed_;
    y_ += dy_ * speed_;
}

void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

void Ball::setVelocity(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}

void Ball::reverseX() {
    dx_ = -dx_;
}

void Ball::reverseY() {
    dy_ = -dy_;
}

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

float Ball::getSpeed() const {
    return speed_;
}