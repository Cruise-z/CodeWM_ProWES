#include "Ball.h"

// Constructor implementation
Ball::Ball(int x, int y, int dx, int dy)
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

// Move the ball by updating its position
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

// Get the current X coordinate
int Ball::getX() const {
    return x_;
}

// Get the current Y coordinate
int Ball::getY() const {
    return y_;
}

// Set the X coordinate
void Ball::setX(int x) {
    x_ = x;
}

// Set the Y coordinate
void Ball::setY(int y) {
    y_ = y;
}