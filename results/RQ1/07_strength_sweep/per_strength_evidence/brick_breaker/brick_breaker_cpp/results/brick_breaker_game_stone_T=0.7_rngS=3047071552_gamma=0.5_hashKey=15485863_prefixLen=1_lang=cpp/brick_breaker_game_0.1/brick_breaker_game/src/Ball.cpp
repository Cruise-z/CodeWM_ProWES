#include "Ball.h"

// Constructor implementation
Ball::Ball()
    : x_(0.0f),
      y_(0.0f),
      vx_(0.0f),
      vy_(0.0f) {
}

// Destructor implementation
Ball::~Ball() = default;

// Move the ball based on its current velocity
void Ball::move() {
    x_ += vx_;
    y_ += vy_;
}

// Get the ball's current x position
float Ball::getX() const {
    return x_;
}

// Get the ball's current y position
float Ball::getY() const {
    return y_;
}

// Set the ball's position
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Get the ball's horizontal velocity
float Ball::getVelocityX() const {
    return vx_;
}

// Get the ball's vertical velocity
float Ball::getVelocityY() const {
    return vy_;
}

// Set the ball's velocity
void Ball::setVelocity(float vx, float vy) {
    vx_ = vx;
    vy_ = vy;
}

// Reverse the ball's horizontal velocity
void Ball::reverseVelocityX() {
    vx_ = -vx_;
}

// Reverse the ball's vertical velocity
void Ball::reverseVelocityY() {
    vy_ = -vy_;
}