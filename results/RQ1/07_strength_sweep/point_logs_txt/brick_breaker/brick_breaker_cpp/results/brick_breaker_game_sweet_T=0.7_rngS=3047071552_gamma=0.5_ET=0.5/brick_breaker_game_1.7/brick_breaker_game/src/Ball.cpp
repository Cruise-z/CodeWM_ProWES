#include "Ball.h"

// Constructor implementation
Ball::Ball()
    : x_(0.0f), y_(0.0f), dx_(0.0f), dy_(0.0f) {}

// Move the ball by its velocity
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

// Set the position of the ball
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Set the velocity of the ball
void Ball::setVelocity(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}

// Get the X position of the ball
float Ball::getPositionX() const {
    return x_;
}

// Get the Y position of the ball
float Ball::getPositionY() const {
    return y_;
}

// Get the X velocity of the ball
float Ball::getVelocityX() const {
    return dx_;
}

// Get the Y velocity of the ball
float Ball::getVelocityY() const {
    return dy_;
}