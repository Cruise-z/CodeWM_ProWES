#include "Ball.h"

Ball::Ball(int32_t x, int32_t y, int32_t dx, int32_t dy, uint32_t radius)
    : x_(x), y_(y), dx_(dx), dy_(dy), radius_(radius) {}

void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

void Ball::setPosition(int32_t x, int32_t y) {
    x_ = x;
    y_ = y;
}

void Ball::setVelocity(int32_t dx, int32_t dy) {
    dx_ = dx;
    dy_ = dy;
}

void Ball::reverseX() {
    dx_ = -dx_;
}

void Ball::reverseY() {
    dy_ = -dy_;
}

int32_t Ball::getX() const {
    return x_;
}

int32_t Ball::getY() const {
    return y_;
}

int32_t Ball::getDx() const {
    return dx_;
}

int32_t Ball::getDy() const {
    return dy_;
}

uint32_t Ball::getRadius() const {
    return radius_;
}