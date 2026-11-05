#include "Ball.h"

// Constructor with default position and velocity
Ball::Ball()
    : x_(400.0f)
    , y_(300.0f)
    , vx_(2.0f)
    , vy_(2.0f) {}

// Move the ball based on its current velocity
void Ball::move() {
    x_ += vx_;
    y_ += vy_;
}

// Get the current x position of the ball
float Ball::getX() const {
    return x_;
}

// Get the current y position of the ball
float Ball::getY() const {
    return y_;
}

// Set the position of the ball
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Get the velocity in x direction
float Ball::getVelocityX() const {
    return vx_;
}

// Get the velocity in y direction
float Ball::getVelocityY() const {
    return vy_;
}

// Set the velocity in x direction
void Ball::setVelocityX(float vx) {
    vx_ = vx;
}

// Set the velocity in y direction
void Ball::setVelocityY(float vy) {
    vy_ = vy;
}