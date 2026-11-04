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

// Reset ball to center with given velocity
void Ball::reset(int dx, int dy) {
    x_ = 400;  // Center of screen (assuming 800px width)
    y_ = 300;  // Center of screen (assuming 600px height)
    dx_ = dx;
    dy_ = dy;
}