#include "Ball.h"

Ball::Ball(int x, int y, int dx, int dy)
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

void Ball::move() {
    x_ += dx_;
    y_ += dy_;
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

void Ball::setX(int x) {
    x_ = x;
}

void Ball::setY(int y) {
    y_ = y;
}

void Ball::setDX(int dx) {
    dx_ = dx;
}

void Ball::setDY(int dy) {
    dy_ = dy;
}