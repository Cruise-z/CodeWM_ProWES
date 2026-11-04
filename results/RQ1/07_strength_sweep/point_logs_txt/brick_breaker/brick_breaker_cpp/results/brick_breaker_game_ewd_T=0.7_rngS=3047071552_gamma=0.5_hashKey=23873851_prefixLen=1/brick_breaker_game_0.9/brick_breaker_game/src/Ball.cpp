#include "Ball.h"

// Constructor implementation
Ball::Ball(float x, float y, float dx, float dy, float width, float height)
    : x_(x), y_(y), dx_(dx), dy_(dy), width_(width), height_(height) {}

// Move the ball according to its velocity
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

// Get the current x coordinate
float Ball::getX() const {
    return x_;
}

// Get the current y coordinate
float Ball::getY() const {
    return y_;
}

// Get the horizontal velocity
float Ball::getDX() const {
    return dx_;
}

// Get the vertical velocity
float Ball::getDY() const {
    return dy_;
}

// Get the width of the ball
float Ball::getWidth() const {
    return width_;
}

// Get the height of the ball
float Ball::getHeight() const {
    return height_;
}

// Set the x coordinate
void Ball::setX(float x) {
    x_ = x;
}

// Set the y coordinate
void Ball::setY(float y) {
    y_ = y;
}

// Set the horizontal velocity
void Ball::setDX(float dx) {
    dx_ = dx;
}

// Set the vertical velocity
void Ball::setDY(float dy) {
    dy_ = dy;
}