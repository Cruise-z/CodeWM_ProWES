#include "Ball.h"

Ball::Ball()
    : x_(0.0f),
      y_(0.0f),
      velocity_x_(0.0f),
      velocity_y_(0.0f) {}

Ball::~Ball() = default;

std::string Ball::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
    return "Ball moved";
}

float Ball::getX() const {
    return x_;
}

float Ball::getY() const {
    return y_;
}

float Ball::getVelocityX() const {
    return velocity_x_;
}

float Ball::getVelocityY() const {
    return velocity_y_;
}

void Ball::setX(float x) {
    x_ = x;
}

void Ball::setY(float y) {
    y_ = y;
}

void Ball::setVelocityX(float vx) {
    velocity_x_ = vx;
}

void Ball::setVelocityY(float vy) {
    velocity_y_ = vy;
}