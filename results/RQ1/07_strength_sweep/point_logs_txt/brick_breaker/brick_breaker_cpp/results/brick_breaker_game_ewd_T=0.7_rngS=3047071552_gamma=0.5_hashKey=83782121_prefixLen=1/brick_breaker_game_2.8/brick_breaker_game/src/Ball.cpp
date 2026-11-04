#include "Ball.h"

// Constructor implementation
Ball::Ball(int x, int y, int dx, int dy)
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

// Move the ball by updating its position
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

// Get the current x position of the ball
int Ball::getX() const {
    return x_;
}

// Get the current y position of the ball
int Ball::getY() const {
    return y_;
}

// Set the x position of the ball
void Ball::setX(int x) {
    x_ = x;
}

// Set the y position of the ball
void Ball::setY(int y) {
    y_ = y;
}