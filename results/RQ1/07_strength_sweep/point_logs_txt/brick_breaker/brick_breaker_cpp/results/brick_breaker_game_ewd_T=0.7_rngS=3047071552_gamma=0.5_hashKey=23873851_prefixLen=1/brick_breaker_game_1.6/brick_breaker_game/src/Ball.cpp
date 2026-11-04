#include "Ball.h"

// Constructor implementation with default values
Ball::Ball(float x, float y, float radius)
    : x_(x), y_(y), velocity_x_(0.0f), velocity_y_(0.0f), radius_(radius) {}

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

float Ball::getVelocityX() const {
    return velocity_x_;
}

float Ball::getVelocityY() const {
    return velocity_y_;
}

// Setters
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

void Ball::setVelocity(float vx, float vy) {
    velocity_x_ = vx;
    velocity_y_ = vy;
}

void Ball::setRadius(float radius) {
    radius_ = radius;
}

// Movement logic
void Ball::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
}