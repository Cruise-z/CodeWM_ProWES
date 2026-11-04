#include "Ball.h"

Ball::Ball() : x_(0), y_(0), dx_(2), dy_(2) {}

Ball::~Ball() = default;

void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

void Ball::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

int Ball::getX() const {
    return x_;
}

int Ball::getY() const {
    return y_;
}

void Ball::setVelocityX(int dx) {
    dx_ = dx;
}

void Ball::setVelocityY(int dy) {
    dy_ = dy;
}

int Ball::getVelocityX() const {
    return dx_;
}

int Ball::getVelocityY() const {
    return dy_;
}