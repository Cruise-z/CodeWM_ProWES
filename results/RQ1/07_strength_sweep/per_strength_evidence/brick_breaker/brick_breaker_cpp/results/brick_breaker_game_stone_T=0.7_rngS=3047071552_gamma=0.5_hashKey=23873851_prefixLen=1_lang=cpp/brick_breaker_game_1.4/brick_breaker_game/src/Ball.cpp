#include "Ball.h"

// Constructor implementation
Ball::Ball(float x, float y, float dx, float dy, float radius)
    : x_(x), y_(y), dx_(dx), dy_(dy), radius_(radius) {}

// Move the ball by updating its position
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

// Set the position of the ball
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Set the velocity of the ball
void Ball::setVelocity(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}

// Get the x-coordinate of the ball
float Ball::getX() const {
    return x_;
}

// Get the y-coordinate of the ball
float Ball::getY() const {
    return y_;
}

// Get the radius of the ball
float Ball::getRadius() const {
    return radius_;
}

// Reverse the x-direction of the ball's velocity
void Ball::reverseXDirection() {
    dx_ = -dx_;
}

// Reverse the y-direction of the ball's velocity
void Ball::reverseYDirection() {
    dy_ = -dy_;
}