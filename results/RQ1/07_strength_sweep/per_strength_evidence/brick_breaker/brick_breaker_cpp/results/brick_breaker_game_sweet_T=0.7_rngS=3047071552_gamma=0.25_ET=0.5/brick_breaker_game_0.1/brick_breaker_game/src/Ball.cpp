#include "Ball.h"

// Constructor implementation
Ball::Ball()
    : x_(0.0f), y_(0.0f), dx_(0.0f), dy_(0.0f) {}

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

// Get the ball's x position
float Ball::getX() const {
    return x_;
}

// Get the ball's y position
float Ball::getY() const {
    return y_;
}

// Set the ball's velocity
void Ball::setVelocity(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}

// Get the ball's velocity in x direction
float Ball::getDx() const {
    return dx_;
}

// Get the ball's velocity in y direction
float Ball::getDy() const {
    return dy_;
}