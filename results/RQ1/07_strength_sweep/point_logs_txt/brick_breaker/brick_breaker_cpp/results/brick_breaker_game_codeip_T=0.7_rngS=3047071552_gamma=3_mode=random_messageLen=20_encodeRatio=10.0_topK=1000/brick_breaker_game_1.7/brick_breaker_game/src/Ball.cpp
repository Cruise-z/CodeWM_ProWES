#include "Ball.h"

// Constructor implementation
Ball::Ball(float x, float y, float dx, float dy, float radius)
    : x_(x), y_(y), dx_(dx), dy_(dy), radius_(radius) {}

// Move the ball by updating its position based on direction
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

// Set the position of the ball
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Set the direction of the ball
void Ball::setDirection(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}

// Get the x coordinate of the ball
float Ball::getX() const {
    return x_;
}

// Get the y coordinate of the ball
float Ball::getY() const {
    return y_;
}

// Get the x direction of the ball
float Ball::getDirectionX() const {
    return dx_;
}

// Get the y direction of the ball
float Ball::getDirectionY() const {
    return dy_;
}

// Get the radius of the ball
float Ball::getRadius() const {
    return radius_;
}