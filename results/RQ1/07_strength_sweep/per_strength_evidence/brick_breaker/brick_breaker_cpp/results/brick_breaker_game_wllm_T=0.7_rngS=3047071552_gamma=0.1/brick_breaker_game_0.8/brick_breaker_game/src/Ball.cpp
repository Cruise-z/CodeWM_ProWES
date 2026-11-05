#include "Ball.h"

// Define static constants
const float Ball::kDefaultRadius = 10.0f;
const float Ball::kDefaultSpeed = 5.0f;

// Constructor implementation
Ball::Ball() 
    : x_(400.0f),           // Center of screen
      y_(300.0f),           // Center of screen
      velocity_x_(kDefaultSpeed),
      velocity_y_(kDefaultSpeed) {
}

// Destructor implementation
Ball::~Ball() = default;

// Move the ball according to its current velocity
void Ball::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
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
    return velocity_x_;
}

// Get the ball's vertical velocity
float Ball::getVelocityY() const {
    return velocity_y_;
}

// Set the ball's velocity
void Ball::setVelocity(float vx, float vy) {
    velocity_x_ = vx;
    velocity_y_ = vy;
}

// Reverse the ball's horizontal velocity
void Ball::reverseVelocityX() {
    velocity_x_ = -velocity_x_;
}

// Reverse the ball's vertical velocity
void Ball::reverseVelocityY() {
    velocity_y_ = -velocity_y_;
}