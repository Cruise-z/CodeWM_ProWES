#include "Ball.h"

// Constructor implementation
Ball::Ball(int x, int y, int dx, int dy)
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

// Move the ball by its velocity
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

// Get the x coordinate of the ball
int Ball::getX() const {
    return x_;
}

// Get the y coordinate of the ball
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