#include "Ball.h"

// Constructor implementation
Ball::Ball(int x, int y, int dx, int dy)
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

// Move the ball by updating its position
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

// Set the position of the ball
void Ball::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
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
int Ball::getDx() const {
    return dx_;
}

// Get the vertical velocity of the ball
int Ball::getDy() const {
    return dy_;
}