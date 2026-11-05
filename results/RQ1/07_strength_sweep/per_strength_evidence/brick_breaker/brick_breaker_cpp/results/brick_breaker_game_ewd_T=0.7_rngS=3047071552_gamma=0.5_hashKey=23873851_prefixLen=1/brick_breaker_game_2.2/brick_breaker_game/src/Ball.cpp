#include "Ball.h"

// Move the ball according to its current velocity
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

// Set the x position of the ball
void Ball::setX(float x) {
    x_ = x;
}

// Set the y position of the ball
void Ball::setY(float y) {
    y_ = y;
}

// Get the horizontal velocity of the ball
float Ball::getVelocityX() const {
    return vx_;
}

// Get the vertical velocity of the ball
float Ball::getVelocityY() const {
    return vy_;
}

// Set the horizontal velocity of the ball
void Ball::setVelocityX(float vx) {
    vx_ = vx;
}

// Set the vertical velocity of the ball
void Ball::setVelocityY(float vy) {
    vy_ = vy;
}