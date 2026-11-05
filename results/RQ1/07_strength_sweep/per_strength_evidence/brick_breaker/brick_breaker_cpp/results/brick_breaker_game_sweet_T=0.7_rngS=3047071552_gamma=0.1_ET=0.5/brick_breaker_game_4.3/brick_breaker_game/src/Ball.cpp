#include "Ball.h"

// Default constructor
Ball::Ball() 
    : x_(0.0f), y_(0.0f), dx_(0.0f), dy_(0.0f), radius_(10.0f) {}

// Parameterized constructor
Ball::Ball(float x, float y, float dx, float dy, float radius)
    : x_(x), y_(y), dx_(dx), dy_(dy), radius_(radius) {}

// Getters
float Ball::getX() const {
    return x_;
}

float Ball::getY() const {
    return y_;
}

float Ball::getDx() const {
    return dx_;
}

float Ball::getDy() const {
    return dy_;
}

float Ball::getRadius() const {
    return radius_;
}

// Setters
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

void Ball::setVelocity(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}

// Move the ball according to its velocity
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

// Reverse the X velocity of the ball
void Ball::reverseX() {
    dx_ = -dx_;
}

// Reverse the Y velocity of the ball
void Ball::reverseY() {
    dy_ = -dy_;
}