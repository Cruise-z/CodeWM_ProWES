#include "Ball.h"

// Constructor implementation with default values
Ball::Ball(float x, float y, float radius)
    : x_(x), y_(y), velocity_x_(2.0f), velocity_y_(2.0f), radius_(radius) {}

// Move the ball based on its velocity
void Ball::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
}

// Getters
float Ball::get_x() const {
    return x_;
}

float Ball::get_y() const {
    return y_;
}

float Ball::get_radius() const {
    return radius_;
}

// Setters
void Ball::set_x(float x) {
    x_ = x;
}

void Ball::set_y(float y) {
    y_ = y;
}

void Ball::set_velocity_x(float vx) {
    velocity_x_ = vx;
}

void Ball::set_velocity_y(float vy) {
    velocity_y_ = vy;
}

void Ball::set_radius(float radius) {
    radius_ = radius;
}

// Reset ball position and velocity
void Ball::reset(float x, float y) {
    x_ = x;
    y_ = y;
    velocity_x_ = 2.0f;
    velocity_y_ = 2.0f;
}