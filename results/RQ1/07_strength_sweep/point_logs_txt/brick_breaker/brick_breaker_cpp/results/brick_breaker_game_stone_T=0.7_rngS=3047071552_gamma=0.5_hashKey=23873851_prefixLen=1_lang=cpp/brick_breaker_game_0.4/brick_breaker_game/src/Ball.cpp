#include "Ball.h"

// Define static constants
const float Ball::kDefaultSpeed = 5.0f;
const float Ball::kRadius = 10.0f;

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

// Get the X velocity of the ball
float Ball::getVelocityX() const {
    return velocity_x_;
}

// Get the Y velocity of the ball
float Ball::getVelocityY() const {
    return velocity_y_;
}

// Set the velocity of the ball
void Ball::setVelocity(float vx, float vy) {
    velocity_x_ = vx;
    velocity_y_ = vy;
}

// Reverse the X velocity (bounce off vertical surface)
void Ball::reverseVelocityX() {
    velocity_x_ = -velocity_x_;
}

// Reverse the Y velocity (bounce off horizontal surface)
void Ball::reverseVelocityY() {
    velocity_y_ = -velocity_y_;
}