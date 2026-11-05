#include "Ball.h"

// Constructor implementation
Ball::Ball()
    : x_(0.0f), y_(0.0f), dx_(1.0f), dy_(1.0f) {}

// Move the ball by its velocity
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

// Set the position of the ball
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Get the x coordinate of the ball
float Ball::getX() const {
    return x_;
}

// Get the y coordinate of the ball
float Ball::getY() const {
    return y_;
}

// Set the direction of the ball
void Ball::setDirection(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}