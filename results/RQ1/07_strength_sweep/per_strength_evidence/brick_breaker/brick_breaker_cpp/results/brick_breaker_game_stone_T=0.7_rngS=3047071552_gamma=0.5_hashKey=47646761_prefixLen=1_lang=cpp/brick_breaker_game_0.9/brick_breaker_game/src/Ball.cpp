#include "Ball.h"

// Constructor implementation
Ball::Ball(float x, float y, float dx, float dy, float radius)
    : x_(x),
      y_(y),
      dx_(dx),
      dy_(dy),
      radius_(radius) {}

// Get the current X position
float Ball::getX() const {
    return x_;
}

// Get the current Y position
float Ball::getY() const {
    return y_;
}

// Get the X velocity
float Ball::getDX() const {
    return dx_;
}

// Get the Y velocity
float Ball::getDY() const {
    return dy_;
}

// Get the ball radius
float Ball::getRadius() const {
    return radius_;
}

// Set the ball's position
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Set the ball's velocity
void Ball::setVelocity(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}

// Move the ball based on its velocity
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}