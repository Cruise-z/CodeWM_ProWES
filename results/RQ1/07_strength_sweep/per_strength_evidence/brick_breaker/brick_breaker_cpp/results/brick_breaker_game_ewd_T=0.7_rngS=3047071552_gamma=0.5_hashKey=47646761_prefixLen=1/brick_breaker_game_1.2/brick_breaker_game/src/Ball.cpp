#include "Ball.h"

// Constructor implementation with default values
Ball::Ball(int x, int y, int dx, int dy)
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

// Getter implementations
int Ball::getX() const {
    return x_;
}

int Ball::getY() const {
    return y_;
}

int Ball::getDX() const {
    return dx_;
}

int Ball::getDY() const {
    return dy_;
}

// Move the ball by updating its position
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

// Reset the ball position
void Ball::reset(int x, int y) {
    x_ = x;
    y_ = y;
}