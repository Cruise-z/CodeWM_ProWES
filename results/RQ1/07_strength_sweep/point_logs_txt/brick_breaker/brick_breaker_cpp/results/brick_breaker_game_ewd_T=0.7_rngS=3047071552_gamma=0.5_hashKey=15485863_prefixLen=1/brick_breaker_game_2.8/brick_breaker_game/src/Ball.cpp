#include "Ball.h"

Ball::Ball(int x, int y, int dx, int dy)
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

void Ball::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

void Ball::setVelocity(int dx, int dy) {
    dx_ = dx;
    dy_ = dy;
}

int Ball::getX() const {
    return x_;
}

int Ball::getY() const {
    return y_;
}

int Ball::getDX() const {
    return dx_;
}

int Ball::getDY() const {
    return dy_;
}