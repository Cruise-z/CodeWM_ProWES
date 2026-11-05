#include "Ball.h"

// Constructor implementation
Ball::Ball(float x, float y, float dx, float dy)
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

// Move the ball based on its velocity
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

// Getters for ball position
float Ball::getX() const {
    return x_;
}

float Ball::getY() const {
    return y_;
}

// Getters for ball velocity
float Ball::getDX() const {
    return dx_;
}

float Ball::getDY() const {
    return dy_;
}

// Setters for ball position
void Ball::setX(float x) {
    x_ = x;
}

void Ball::setY(float y) {
    y_ = y;
}

// Setters for ball velocity
void Ball::setDX(float dx) {
    dx_ = dx;
}

void Ball::setDY(float dy) {
    dy_ = dy;
}