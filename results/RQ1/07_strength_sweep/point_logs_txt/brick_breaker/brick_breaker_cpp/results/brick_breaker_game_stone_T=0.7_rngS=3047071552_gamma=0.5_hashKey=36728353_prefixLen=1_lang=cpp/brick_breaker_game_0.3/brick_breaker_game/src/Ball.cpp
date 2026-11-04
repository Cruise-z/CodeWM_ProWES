#include "Ball.h"

// Constructor implementation
Ball::Ball() 
    : x_(400.0f), 
      y_(300.0f), 
      velocity_x_(2.0f), 
      velocity_y_(2.0f) {}

// Destructor implementation
Ball::~Ball() = default;

// Move the ball according to its current velocity
void Ball::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
}

// Get the current x position of the ball
float Ball::getX() const {
    return x_;
}

// Get the current y position of the ball
float Ball::getY() const {
    return y_;
}

// Get the current x velocity of the ball
float Ball::getVelocityX() const {
    return velocity_x_;
}

// Get the current y velocity of the ball
float Ball::getVelocityY() const {
    return velocity_y_;
}

// Set the position of the ball
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Set the velocity of the ball
void Ball::setVelocity(float vx, float vy) {
    velocity_x_ = vx;
    velocity_y_ = vy;
}

// Reverse the x velocity of the ball
void Ball::reverseXVelocity() {
    velocity_x_ = -velocity_x_;
}

// Reverse the y velocity of the ball
void Ball::reverseYVelocity() {
    velocity_y_ = -velocity_y_;
}