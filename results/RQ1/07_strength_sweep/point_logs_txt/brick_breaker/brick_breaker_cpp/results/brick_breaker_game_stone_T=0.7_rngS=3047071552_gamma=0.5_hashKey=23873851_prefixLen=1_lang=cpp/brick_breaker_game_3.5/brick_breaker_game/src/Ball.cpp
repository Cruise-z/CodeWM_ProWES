#include "Ball.h"

// Constructor implementation
Ball::Ball()
    : x_(0),
      y_(0),
      dx_(2),
      dy_(2) {}

// Move the ball by updating its position based on direction
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

// Set the position of the ball
void Ball::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

// Set the direction of the ball's movement
void Ball::setDirection(int dx, int dy) {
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

// Get the X direction of the ball
int Ball::getDirectionX() const {
    return dx_;
}

// Get the Y direction of the ball
int Ball::getDirectionY() const {
    return dy_;
}