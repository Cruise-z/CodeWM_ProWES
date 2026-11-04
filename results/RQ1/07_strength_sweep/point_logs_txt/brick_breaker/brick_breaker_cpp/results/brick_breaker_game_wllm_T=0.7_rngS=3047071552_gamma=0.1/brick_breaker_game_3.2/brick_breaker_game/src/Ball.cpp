#include "Ball.h"

// Constructor implementation
Ball::Ball(float x, float y, float radius)
    : x_(x), y_(y), velocity_x_(2.0f), velocity_y_(2.0f), radius_(radius) {}

// Move the ball by updating its position based on velocity
void Ball::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
}

// Reverse the horizontal direction of the ball
void Ball::changeDirectionX() {
    velocity_x_ = -velocity_x_;
}

// Reverse the vertical direction of the ball
void Ball::changeDirectionY() {
    velocity_y_ = -velocity_y_;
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

float Ball::getVelocityX() const {
    return velocity_x_;
}

float Ball::getVelocityY() const {
    return velocity_y_;
}

// Setters
void Ball::setX(float x) {
    x_ = x;
}

void Ball::setY(float y) {
    y_ = y;
}

void Ball::setVelocityX(float vx) {
    velocity_x_ = vx;
}

void Ball::setVelocityY(float vy) {
    velocity_y_ = vy;
}