#include "Ball.h"

// Constructor implementation
Ball::Ball(double x, double y, double dx, double dy, double radius)
    : x_(x), y_(y), dx_(dx), dy_(dy), radius_(radius) {}

// Move the ball by updating its position based on velocity
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

// Set the position of the ball
void Ball::setPosition(double x, double y) {
    x_ = x;
    y_ = y;
}

// Set the velocity of the ball
void Ball::setVelocity(double dx, double dy) {
    dx_ = dx;
    dy_ = dy;
}

// Set the radius of the ball
void Ball::setRadius(double radius) {
    radius_ = radius;
}

// Get the x coordinate of the ball
double Ball::getX() const {
    return x_;
}

// Get the y coordinate of the ball
double Ball::getY() const {
    return y_;
}

// Get the horizontal velocity of the ball
double Ball::getDX() const {
    return dx_;
}

// Get the vertical velocity of the ball
double Ball::getDY() const {
    return dy_;
}

// Get the radius of the ball
double Ball::getRadius() const {
    return radius_;
}