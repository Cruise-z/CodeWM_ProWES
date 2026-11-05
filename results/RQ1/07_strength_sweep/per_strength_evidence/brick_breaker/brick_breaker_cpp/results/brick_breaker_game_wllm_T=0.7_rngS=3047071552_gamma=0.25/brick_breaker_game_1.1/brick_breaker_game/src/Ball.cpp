#include "Ball.h"

// Constructor with default values
Ball::Ball(int x, int y, int dx, int dy)
    : x_(x),
      y_(y),
      dx_(dx),
      dy_(dy) {}

// Move the ball according to its velocity
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

// Getters for ball position
int Ball::getX() const {
    return x_;
}

int Ball::getY() const {
    return y_;
}

// Getters for ball velocity
int Ball::getDx() const {
    return dx_;
}

int Ball::getDy() const {
    return dy_;
}

// Setters for ball position
void Ball::setX(int x) {
    x_ = x;
}

void Ball::setY(int y) {
    y_ = y;
}

// Setters for ball velocity
void Ball::setDx(int dx) {
    dx_ = dx;
}

void Ball::setDy(int dy) {
    dy_ = dy;
}