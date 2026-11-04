#include "Ball.h"

// Constructor implementation with default values
Ball::Ball(int x, int y, int dx, int dy)
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

// Getter for x coordinate
int Ball::getX() const {
    return x_;
}

// Getter for y coordinate
int Ball::getY() const {
    return y_;
}

// Setter for position
void Ball::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

// Move the ball by updating its position based on velocity
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}