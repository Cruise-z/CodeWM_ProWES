#include "Ball.h"

// Constructor implementation
Ball::Ball(float x, float y, float radius)
    : x_(x), y_(y), velocity_x_(2.0f), velocity_y_(2.0f), radius_(radius) {}

// Move the ball by updating its position based on velocity
void Ball::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
}

// Reverse the horizontal direction of the ball
void Ball::changeDirectionX() {
    velocity_x_ = -velocity_x_;
}

// Reverse the vertical direction of the ball
void Ball::changeDirectionY() {
    velocity_y_ = -velocity_y_;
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

// Set the x position of the ball
void Ball::setX(float x) {
    x_ = x;
}

// Set the y position of the ball
void Ball::setY(float y) {
    y_ = y;
}