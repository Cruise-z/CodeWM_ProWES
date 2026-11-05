#include "Ball.h"

Ball::Ball()
    : x_(0.0f),
      y_(0.0f),
      dx_(0.0f),
      dy_(0.0f),
      width_(10.0f),
      height_(10.0f) {}

Ball::Ball(float x, float y, float dx, float dy, float width, float height)
    : x_(x),
      y_(y),
      dx_(dx),
      dy_(dy),
      width_(width),
      height_(height) {}

void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

float Ball::getX() const {
    return x_;
}

float Ball::getY() const {
    return y_;
}

float Ball::getDX() const {
    return dx_;
}

float Ball::getDY() const {
    return dy_;
}

float Ball::getWidth() const {
    return width_;
}

float Ball::getHeight() const {
    return height_;
}

void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

void Ball::setVelocity(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}

void Ball::reverseDX() {
    dx_ = -dx_;
}

void Ball::reverseDY() {
    dy_ = -dy_;
}