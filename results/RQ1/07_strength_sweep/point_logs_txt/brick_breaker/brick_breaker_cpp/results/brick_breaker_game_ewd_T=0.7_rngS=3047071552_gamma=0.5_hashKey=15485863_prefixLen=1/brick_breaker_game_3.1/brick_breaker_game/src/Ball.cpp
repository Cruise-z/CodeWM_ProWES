#include "Ball.h"

// Constructor implementation with default values
Ball::Ball(int x, int y, int dx, int dy, int radius)
    : x_(x), y_(y), dx_(dx), dy_(dy), radius_(radius) {}

// Getter implementations
int Ball::getX() const {
    return x_;
}

int Ball::getY() const {
    return y_;
}

int Ball::getDx() const {
    return dx_;
}

int Ball::getDy() const {
    return dy_;
}

int Ball::getRadius() const {
    return radius_;
}

// Setter implementations
void Ball::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

void Ball::setVelocity(int dx, int dy) {
    dx_ = dx;
    dy_ = dy;
}

void Ball::setRadius(int radius) {
    radius_ = radius;
}

// Movement logic implementation
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}