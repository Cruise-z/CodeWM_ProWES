#include "Ball.h"

Ball::Ball(float x, float y, float dx, float dy, float speed)
    : x_(x), y_(y), dx_(dx), dy_(dy), speed_(speed) {}

void Ball::move() {
    x_ += dx_ * speed_;
    y_ += dy_ * speed_;
}

void Ball::reset() {
    x_ = 0.0f;
    y_ = 0.0f;
    dx_ = 1.0f;
    dy_ = 1.0f;
    speed_ = 5.0f;
}

float Ball::getX() const {
    return x_;
}

float Ball::getY() const {
    return y_;
}

float Ball::getDx() const {
    return dx_;
}

float Ball::getDy() const {
    return dy_;
}

float Ball::getSpeed() const {
    return speed_;
}

void Ball::setX(float x) {
    x_ = x;
}

void Ball::setY(float y) {
    y_ = y;
}

void Ball::setDx(float dx) {
    dx_ = dx;
}

void Ball::setDy(float dy) {
    dy_ = dy;
}

void Ball::setSpeed(float speed) {
    speed_ = speed;
}