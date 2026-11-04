#include "Ball.h"

// Constructor implementation with default values
Ball::Ball(float x, float y, float radius)
    : x_(x), y_(y), velocity_x_(5.0f), velocity_y_(5.0f), radius_(radius) {}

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
void Ball::set_position(float x, float y) {
    x_ = x;
    y_ = y;
}

void Ball::set_velocity(float vx, float vy) {
    velocity_x_ = vx;
    velocity_y_ = vy;
}

// Reset ball to initial position
void Ball::reset() {
    x_ = 0.0f;
    y_ = 0.0f;
    velocity_x_ = 5.0f;
    velocity_y_ = 5.0f;
}