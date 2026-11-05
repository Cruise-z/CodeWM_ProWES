#include "Ball.h"

// Define static constants
const float Ball::kDefaultSpeed = 5.0f;
const float Ball::kRadius = 10.0f;

// Constructor implementation
Ball::Ball() : x_(400.0f), y_(300.0f), vx_(kDefaultSpeed), vy_(kDefaultSpeed) {
    // Initialize ball at center with default velocity
}

// Destructor implementation
Ball::~Ball() {
    // No dynamic memory allocation, so nothing to clean up
}

// Move the ball according to its current velocity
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