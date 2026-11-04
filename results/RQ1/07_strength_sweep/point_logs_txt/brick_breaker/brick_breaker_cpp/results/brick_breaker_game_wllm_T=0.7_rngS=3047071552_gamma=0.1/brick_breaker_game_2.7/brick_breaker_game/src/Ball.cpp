#include "Ball.h"

// Constructor implementation
Ball::Ball() : x_(0.0f), y_(0.0f), velocity_x_(0.0f), velocity_y_(0.0f) {}

// Destructor implementation
Ball::~Ball() = default;

// Get the current x-coordinate of the ball
float Ball::getX() const {
    return x_;
}

// Get the current y-coordinate of the ball
float Ball::getY() const {
    return y_;
}

// Get the ball's horizontal velocity
float Ball::getVelocityX() const {
    return velocity_x_;
}

// Get the ball's vertical velocity
float Ball::getVelocityY() const {
    return velocity_y_;
}

// Set the ball's position
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Set the ball's velocity
void Ball::setVelocity(float vx, float vy) {
    velocity_x_ = vx;
    velocity_y_ = vy;
}

// Update the ball's position based on its velocity
void Ball::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
}

// Reverse the ball's horizontal velocity
void Ball::reverseXVelocity() {
    velocity_x_ = -velocity_x_;
}

// Reverse the ball's vertical velocity
void Ball::reverseYVelocity() {
    velocity_y_ = -velocity_y_;
}