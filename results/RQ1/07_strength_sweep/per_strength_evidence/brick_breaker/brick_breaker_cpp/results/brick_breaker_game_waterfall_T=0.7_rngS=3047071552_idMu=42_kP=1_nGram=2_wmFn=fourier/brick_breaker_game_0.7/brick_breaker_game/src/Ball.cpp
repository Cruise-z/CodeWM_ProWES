#include "Ball.h"

Ball::Ball()
    : x_(0.0f), 
      y_(0.0f),
      dx_(0.0f),
      dy_(0.0f) {}

Ball::~Ball() = default;

void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

float Ball::getX() const {
    return x_;
}

float Ball::getY() const {
    return y_;
}

void Ball::setVelocityX(float dx) {
    dx_ = dx;
}

void Ball::setVelocityY(float dy) {
    dy_ = dy;
}

float Ball::getVelocityX() const {
    return dx_;
}

float Ball::getVelocityY() const {
    return dy_;
}