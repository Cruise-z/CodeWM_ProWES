#include "Ball.h"

// Constructor implementation
Ball::Ball(float x, float y, float dx, float dy, float radius)
    : x_(x), y_(y), dx_(dx), dy_(dy), radius_(radius) {}

// Move the ball by updating its position based on velocity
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

// Reverse the horizontal direction of the ball's velocity
void Ball::reverseX() {
    dx_ = -dx_;
}

// Reverse the vertical direction of the ball's velocity
void Ball::reverseY() {
    dy_ = -dy_;
}

// Get the current x position of the ball
float Ball::getX() const {
    return x_;
}

// Get the current y position of the ball
float Ball::getY() const {
    return y_;
}

// Get the radius of the ball
float Ball::getRadius() const {
    return radius_;
}