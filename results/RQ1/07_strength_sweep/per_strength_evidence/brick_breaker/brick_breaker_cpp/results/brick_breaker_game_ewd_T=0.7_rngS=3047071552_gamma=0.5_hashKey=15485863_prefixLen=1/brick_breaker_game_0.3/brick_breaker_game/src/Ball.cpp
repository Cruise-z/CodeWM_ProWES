#include "Ball.h"

// Constructor implementation
Ball::Ball()
    : x_(400.0f),
      y_(300.0f),
      dx_(2.0f),
      dy_(2.0f),
      speed_(2.0f) {}

// Get the current X position of the ball
float Ball::getX() const {
    return x_;
}

// Get the current Y position of the ball
float Ball::getY() const {
    return y_;
}

// Set the position of the ball
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Move the ball according to its velocity
void Ball::move() {
    x_ += dx_ * speed_;
    y_ += dy_ * speed_;
}

// Reverse the ball's horizontal direction
void Ball::reverseXDirection() {
    dx_ = -dx_;
}

// Reverse the ball's vertical direction
void Ball::reverseYDirection() {
    dy_ = -dy_;
}

// Get the ball's speed
float Ball::getSpeed() const {
    return speed_;
}

// Set the ball's speed
void Ball::setSpeed(float speed) {
    speed_ = speed;
}