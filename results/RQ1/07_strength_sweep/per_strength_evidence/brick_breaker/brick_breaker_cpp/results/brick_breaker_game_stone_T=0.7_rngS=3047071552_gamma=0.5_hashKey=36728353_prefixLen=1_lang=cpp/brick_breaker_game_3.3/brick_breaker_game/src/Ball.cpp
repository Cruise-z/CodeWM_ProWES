#include "Ball.h"

Ball::Ball()
    : x_(400.0f),      // Default center position
      y_(300.0f),
      vx_(0.0f),      // Default zero velocity
      vy_(0.0f) {}

Ball::~Ball() = default;

bool Ball::move() {
    // Update position based on velocity
    x_ += vx_;
    y_ += vy_;
    
    // Return success (movement always succeeds for now)
    return true;
}

float Ball::getX() const {
    return x_;
}

float Ball::getY() const {
    return y_;
}

float Ball::getVelocityX() const {
    return vx_;
}

float Ball::getVelocityY() const {
    return vy_;
}

void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

void Ball::setVelocity(float vx, float vy) {
    vx_ = vx;
    vy_ = vy;
}

void Ball::reverseXVelocity() {
    vx_ = -vx_;
}

void Ball::reverseYVelocity() {
    vy_ = -vy_;
}