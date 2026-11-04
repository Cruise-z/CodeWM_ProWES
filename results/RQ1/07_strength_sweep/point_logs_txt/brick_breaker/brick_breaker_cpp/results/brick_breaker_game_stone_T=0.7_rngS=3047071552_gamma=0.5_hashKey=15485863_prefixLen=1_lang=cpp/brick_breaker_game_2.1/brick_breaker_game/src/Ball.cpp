#include "Ball.h"

// Constructor implementation with default values
Ball::Ball(float x, float y, float dx, float dy, float radius)
    : x_(x), y_(y), dx_(dx), dy_(dy), radius_(radius) {}

// Move the ball based on its velocity
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

// Getters
float Ball::getX() const {
    return x_;
}

float Ball::getY() const {
    return y_;
}

float Ball::getRadius() const {
    return radius_;
}

// Setters
void Ball::setX(float x) {
    x_ = x;
}

void Ball::setY(float y) {
    y_ = y;
}

void Ball::setDx(float dx) {
    dx_ = dx;
}

void Ball::setDy(float dy) {
    dy_ = dy;
}

void Ball::setVelocity(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}