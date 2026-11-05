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

// Get the current x position
float Ball::getX() const {
    return x_;
}

// Get the current y position
float Ball::getY() const {
    return y_;
}

// Get the horizontal velocity
float Ball::getDX() const {
    return dx_;
}

// Get the vertical velocity
float Ball::getDY() const {
    return dy_;
}