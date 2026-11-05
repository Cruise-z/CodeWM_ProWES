#include "Ball.h"

// Constructor with default values
Ball::Ball(double x, double y, double radius) 
    : x_(x), y_(y), velocity_x_(5.0), velocity_y_(5.0), radius_(radius) {}

// Move the ball based on its velocity
void Ball::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
}

// Getters
double Ball::get_x() const {
    return x_;
}

double Ball::get_y() const {
    return y_;
}

double Ball::get_radius() const {
    return radius_;
}

// Setters
void Ball::set_position(double x, double y) {
    x_ = x;
    y_ = y;
}

void Ball::set_velocity(double vx, double vy) {
    velocity_x_ = vx;
    velocity_y_ = vy;
}

void Ball::set_radius(double radius) {
    radius_ = radius;
}

// Reset ball to initial state
void Ball::reset() {
    x_ = 0.0;
    y_ = 0.0;
    velocity_x_ = 5.0;
    velocity_y_ = 5.0;
    radius_ = 5.0;
}

// Get current horizontal velocity
double Ball::get_velocity_x() const {
    return velocity_x_;
}

// Get current vertical velocity
double Ball::get_velocity_y() const {
    return velocity_y_;
}