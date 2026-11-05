#include "Ball.h"

// Constructor implementation
Ball::Ball(float x, float y, float dx, float dy, float radius)
    : x_(x), y_(y), dx_(dx), dy_(dy), radius_(radius) {}

// Move the ball by updating its position based on velocity
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

// Update the position of the ball
void Ball::updatePosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Update the velocity of the ball
void Ball::updateVelocity(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}

// Get the current x position of the ball
float Ball::getX() const {
    return x_;
}

// Get the current y position of the ball
float Ball::getY() const {
    return y_;
}

// Get the current x velocity of the ball
float Ball::getDX() const {
    return dx_;
}

// Get the current y velocity of the ball
float Ball::getDY() const {
    return dy_;
}

// Get the radius of the ball
float Ball::getRadius() const {
    return radius_;
}