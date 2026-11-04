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

float Ball::getDx() const {
    return dx_;
}

float Ball::getDy() const {
    return dy_;
}

// Setters for ball properties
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

void Ball::setRadius(float radius) {
    radius_ = radius;
}

// Reverse the ball's horizontal direction
void Ball::reverseX() {
    dx_ = -dx_;
}

// Reverse the ball's vertical direction
void Ball::reverseY() {
    dy_ = -dy_;
}