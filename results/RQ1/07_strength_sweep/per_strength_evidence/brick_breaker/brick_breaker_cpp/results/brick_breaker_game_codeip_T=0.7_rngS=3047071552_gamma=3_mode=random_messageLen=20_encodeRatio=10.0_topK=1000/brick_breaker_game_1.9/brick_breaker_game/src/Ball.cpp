#include "Ball.h"

// Constructor implementation
Ball::Ball(int x, int y, int dx, int dy)
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

// Move the ball by updating its position based on velocity
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

// Set the position of the ball
void Ball::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

// Set the velocity of the ball
void Ball::setVelocity(int dx, int dy) {
    dx_ = dx;
    dy_ = dy;
}

// Get the current X position of the ball
int Ball::getX() const {
    return x_;
}

// Get the current Y position of the ball
int Ball::getY() const {
    return y_;
}

// Get the horizontal velocity of the ball
int Ball::getDX() const {
    return dx_;
}

// Get the vertical velocity of the ball
int Ball::getDY() const {
    return dy_;
}