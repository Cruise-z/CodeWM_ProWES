#include "Ball.h"

// Constructor implementation
Ball::Ball(float x, float y, float radius)
    : x_(x), y_(y), velocity_x_(0.0f), velocity_y_(0.0f), radius_(radius) {}

// Move the ball by updating its position based on velocity
void Ball::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
}

// Set the position of the ball
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Set the velocity of the ball
void Ball::setVelocity(float vx, float vy) {
    velocity_x_ = vx;
    velocity_y_ = vy;
}

// Reverse the x-velocity of the ball
void Ball::reverseXVelocity() {
    velocity_x_ = -velocity_x_;
}

// Reverse the y-velocity of the ball
void Ball::reverseYVelocity() {
    velocity_y_ = -velocity_y_;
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

// Get the x-velocity of the ball
float Ball::getVelocityX() const {
    return velocity_x_;
}

// Get the y-velocity of the ball
float Ball::getVelocityY() const {
    return velocity_y_;
}