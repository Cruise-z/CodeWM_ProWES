#include "Ball.h"

// Constructor implementation
Ball::Ball(double x, double y, double velocity_x, double velocity_y, double radius)
    : x_(x), y_(y), velocity_x_(velocity_x), velocity_y_(velocity_y), radius_(radius) {}

// Getters
double Ball::getX() const {
    return x_;
}

double Ball::getY() const {
    return y_;
}

double Ball::getVelocityX() const {
    return velocity_x_;
}

double Ball::getVelocityY() const {
    return velocity_y_;
}

double Ball::getRadius() const {
    return radius_;
}

// Setters
void Ball::setX(double x) {
    x_ = x;
}

void Ball::setY(double y) {
    y_ = y;
}

void Ball::setVelocityX(double velocity_x) {
    velocity_x_ = velocity_x;
}

void Ball::setVelocityY(double velocity_y) {
    velocity_y_ = velocity_y;
}

void Ball::setRadius(double radius) {
    radius_ = radius;
}

// Move the ball based on its velocity
void Ball::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
}

// Reverse the horizontal velocity
void Ball::reverseXVelocity() {
    velocity_x_ = -velocity_x_;
}

// Reverse the vertical velocity
void Ball::reverseYVelocity() {
    velocity_y_ = -velocity_y_;
}

// Reset the ball to center with given velocity
void Ball::reset(double velocity_x, double velocity_y) {
    x_ = 400.0;  // Center of screen
    y_ = 300.0;  // Center of screen
    velocity_x_ = velocity_x;
    velocity_y_ = velocity_y;
}