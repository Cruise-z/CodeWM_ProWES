#include "Ball.h"

Ball::Ball()
    : x_(0.0f), y_(0.0f), vx_(0.0f), vy_(0.0f), radius_(10.0f) {}

Ball::Ball(float x, float y, float vx, float vy, float radius)
    : x_(x), y_(y), vx_(vx), vy_(vy), radius_(radius) {}

float Ball::getX() const {
    return x_;
}

float Ball::getY() const {
    return y_;
}

float Ball::getVx() const {
    return vx_;
}

float Ball::getVy() const {
    return vy_;
}

float Ball::getRadius() const {
    return radius_;
}

void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

void Ball::setVelocity(float vx, float vy) {
    vx_ = vx;
    vy_ = vy;
}

void Ball::move() {
    x_ += vx_;
    y_ += vy_;
}

void Ball::reverseX() {
    vx_ = -vx_;
}

void Ball::reverseY() {
    vy_ = -vy_;
}