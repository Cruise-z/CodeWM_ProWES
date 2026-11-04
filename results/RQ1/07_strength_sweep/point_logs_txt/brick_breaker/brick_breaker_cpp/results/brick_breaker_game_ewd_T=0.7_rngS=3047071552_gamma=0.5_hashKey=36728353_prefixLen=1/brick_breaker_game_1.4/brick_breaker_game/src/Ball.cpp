#include "Ball.h"

// Constructor implementation with default values
Ball::Ball(int x, int y, int dx, int dy, int radius)
    : x_(x), y_(y), dx_(dx), dy_(dy), radius_(radius) {}

// Move the ball based on its velocity
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

// Getters
int Ball::getX() const {
    return x_;
}

int Ball::getY() const {
    return y_;
}

int Ball::getRadius() const {
    return radius_;
}

// Setters
void Ball::setX(int x) {
    x_ = x;
}

void Ball::setY(int y) {
    y_ = y;
}

void Ball::setDx(int dx) {
    dx_ = dx;
}

void Ball::setDy(int dy) {
    dy_ = dy;
}

void Ball::setRadius(int radius) {
    radius_ = radius;
}

// Reset ball to initial position
void Ball::reset() {
    x_ = 0;
    y_ = 0;
    dx_ = 5;
    dy_ = 5;
    radius_ = 10;
}