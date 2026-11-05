#include "Ball.h"

Ball::Ball(int x, int y, int dx, int dy)
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

// Getters
int Ball::getX() const {
    return x_;
}

int Ball::getY() const {
    return y_;
}

int Ball::getDx() const {
    return dx_;
}

int Ball::getDy() const {
    return dy_;
}

// Setters
void Ball::setX(int x) {
    x_ = x;
}

void Ball::setY(int y) {
    y_ = y;
}

void Ball::setDx(int dx) {
    dx_ = dx;
}

void Ball::setDy(int dy) {
    dy_ = dy;
}