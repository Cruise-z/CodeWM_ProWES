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

// Get the x component of the velocity
float Ball::getVelocityX() const {
    return dx_;
}

// Get the y component of the velocity
float Ball::getVelocityY() const {
    return dy_;
}