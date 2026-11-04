#include "Ball.h"

// Default values initialization
const float Ball::kDefaultX = 400.0f;
const float Ball::kDefaultY = 300.0f;
const float Ball::kDefaultDX = 2.0f;
const float Ball::kDefaultDY = -2.0f;

// Constructor implementation
Ball::Ball()
    : x_(kDefaultX),
      y_(kDefaultY),
      dx_(kDefaultDX),
      dy_(kDefaultDY) {}

// Destructor implementation
Ball::~Ball() = default;

// Move the ball according to its current velocity
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

// Set the ball's position
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Get the ball's current x-position
float Ball::getX() const {
    return x_;
}

// Get the ball's current y-position
float Ball::getY() const {
    return y_;
}

// Set the ball's velocity
void Ball::setVelocity(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}

// Get the ball's current velocity in x-direction
float Ball::getDX() const {
    return dx_;
}

// Get the ball's current velocity in y-direction
float Ball::getDY() const {
    return dy_;
}

// Reverse the ball's horizontal velocity
void Ball::reverseDX() {
    dx_ = -dx_;
}

// Reverse the ball's vertical velocity
void Ball::reverseDY() {
    dy_ = -dy_;
}