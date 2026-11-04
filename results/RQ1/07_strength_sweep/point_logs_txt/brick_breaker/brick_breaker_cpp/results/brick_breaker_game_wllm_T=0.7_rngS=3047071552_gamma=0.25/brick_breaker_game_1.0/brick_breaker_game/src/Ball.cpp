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

int Ball::getDX() const {
    return dx_;
}

int Ball::getDY() const {
    return dy_;
}

int Ball::getRadius() const {
    return radius_;
}

// Setter implementations
void Ball::setX(int x) {
    x_ = x;
}

void Ball::setY(int y) {
    y_ = y;
}

void Ball::setDX(int dx) {
    dx_ = dx;
}

void Ball::setDY(int dy) {
    dy_ = dy;
}

void Ball::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

// Movement logic implementation
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}