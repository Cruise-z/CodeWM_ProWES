#include "Ball.h"

Ball::Ball(float x, float y, float dx, float dy, float radius)
    : x_(x), y_(y), dx_(dx), dy_(dy), radius_(radius) {}

void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

void Ball::updatePosition(float newX, float newY) {
    x_ = newX;
    y_ = newY;
}

void Ball::updateVelocity(float newDx, float newDy) {
    dx_ = newDx;
    dy_ = newDy;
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

float Ball::getRadius() const {
    return radius_;
}