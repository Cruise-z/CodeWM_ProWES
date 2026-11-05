#include "Ball.h"

// Constructor with default values
Ball::Ball(float x, float y, float dx, float dy, float radius)
    : x_(x), y_(y), dx_(dx), dy_(dy), radius_(radius) {}

// Move the ball based on its velocity
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

// Getters for ball properties
float Ball::getX() const {
    return x_;
}

float Ball::getY() const {
    return y_;
}

float Ball::getRadius() const {
    return radius_;
}

float Ball::getDX() const {
    return dx_;
}

float Ball::getDY() const {
    return dy_;
}

// Setters for ball properties
void Ball::setX(float x) {
    x_ = x;
}

void Ball::setY(float y) {
    y_ = y;
}

void Ball::setDX(float dx) {
    dx_ = dx;
}

void Ball::setDY(float dy) {
    dy_ = dy;
}

void Ball::setRadius(float radius) {
    radius_ = radius;
}