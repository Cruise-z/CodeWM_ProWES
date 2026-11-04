#include "Ball.h"

// Constructor implementation
Ball::Ball(float x, float y, float dx, float dy, float radius)
    : x_(x), y_(y), dx_(dx), dy_(dy), radius_(radius) {}

// Move the ball by updating its position based on velocity
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

// Update the ball's position
void Ball::updatePosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Update the ball's velocity
void Ball::updateVelocity(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}

// Get the ball's x coordinate
float Ball::getX() const {
    return x_;
}

// Get the ball's y coordinate
float Ball::getY() const {
    return y_;
}

// Get the ball's horizontal velocity
float Ball::getDX() const {
    return dx_;
}

// Get the ball's vertical velocity
float Ball::getDY() const {
    return dy_;
}

// Get the ball's radius
float Ball::getRadius() const {
    return radius_;
}