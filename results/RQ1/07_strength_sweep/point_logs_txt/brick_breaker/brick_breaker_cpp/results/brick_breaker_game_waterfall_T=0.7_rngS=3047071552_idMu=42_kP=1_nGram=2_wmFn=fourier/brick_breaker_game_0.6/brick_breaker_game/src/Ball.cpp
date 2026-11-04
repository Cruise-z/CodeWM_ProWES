#include "Ball.h"

// Constructor implementation
Ball::Ball() : x_(0.0f), y_(0.0f), vx_(0.0f), vy_(0.0f), radius_(10.0f) {}

// Destructor implementation
Ball::~Ball() = default;

// Move the ball according to its current velocity
void Ball::move() {
    x_ += vx_;
    y_ += vy_;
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
    return vx_;
}

// Get the Y velocity of the ball
float Ball::getVelocityY() const {
    return vy_;
}

// Set the velocity of the ball
void Ball::setVelocity(float vx, float vy) {
    vx_ = vx;
    vy_ = vy;
}

// Reverse the horizontal velocity (bounce off walls or paddle)
void Ball::reverseVelocityX() {
    vx_ = -vx_;
}

// Reverse the vertical velocity (bounce off ceiling/floor or bricks)
void Ball::reverseVelocityY() {
    vy_ = -vy_;
}