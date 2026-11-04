#include "Ball.h"

// Constructor implementation
Ball::Ball(int x, int y, int dx, int dy)
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

// Move the ball by its velocity
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

// Get the current x position
int Ball::getX() const {
    return x_;
}

// Get the current y position
int Ball::getY() const {
    return y_;
}