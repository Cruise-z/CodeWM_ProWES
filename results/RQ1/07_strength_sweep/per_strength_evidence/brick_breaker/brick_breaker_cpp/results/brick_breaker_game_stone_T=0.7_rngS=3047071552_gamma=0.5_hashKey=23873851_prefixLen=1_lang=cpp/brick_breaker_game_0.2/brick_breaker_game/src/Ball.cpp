#include "Ball.h"

Ball::Ball() 
    : x_(400.0f), 
      y_(300.0f), 
      dx_(2.0f), 
      dy_(-2.0f), 
      width_(10.0f), 
      height_(10.0f) {}

Ball::Ball(float x, float y, float dx, float dy)
    : x_(x), 
      y_(y), 
      dx_(dx), 
      dy_(dy), 
      width_(10.0f), 
      height_(10.0f) {}

Ball::~Ball() = default;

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

float Ball::getDx() const {
    return dx_;
}

float Ball::getDy() const {
    return dy_;
}

void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

void Ball::setVelocity(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}

float Ball::getWidth() const {
    return width_;
}

float Ball::getHeight() const {
    return height_;
}