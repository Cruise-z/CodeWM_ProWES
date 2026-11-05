#include "Ball.h"

Ball::Ball() 
    : x_(400.0f), 
      y_(300.0f), 
      velocity_x_(3.0f), 
      velocity_y_(-3.0f), 
      radius_(10.0f) {}

float Ball::getX() const {
    return x_;
}

float Ball::getY() const {
    return y_;
}

float Ball::getRadius() const {
    return radius_;
}

void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

void Ball::setVelocity(float vx, float vy) {
    velocity_x_ = vx;
    velocity_y_ = vy;
}

void Ball::setRadius(float radius) {
    radius_ = radius;
}

void Ball::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
}