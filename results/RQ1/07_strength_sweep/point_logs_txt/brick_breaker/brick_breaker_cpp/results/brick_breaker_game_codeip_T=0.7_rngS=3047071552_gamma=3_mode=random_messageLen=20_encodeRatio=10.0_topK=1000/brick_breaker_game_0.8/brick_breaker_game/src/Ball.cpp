#include "Ball.h"

// Constructor implementation
Ball::Ball()
    : x_(400),
      y_(300),
      dx_(2),
      dy_(-2) {}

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
int Ball::getPositionX() const {
    return x_;
}

// Get the current Y position of the ball
int Ball::getPositionY() const {
    return y_;
}

// Get the current X velocity of the ball
int Ball::getVelocityX() const {
    return dx_;
}

// Get the current Y velocity of the ball
int Ball::getVelocityY() const {
    return dy_;
}