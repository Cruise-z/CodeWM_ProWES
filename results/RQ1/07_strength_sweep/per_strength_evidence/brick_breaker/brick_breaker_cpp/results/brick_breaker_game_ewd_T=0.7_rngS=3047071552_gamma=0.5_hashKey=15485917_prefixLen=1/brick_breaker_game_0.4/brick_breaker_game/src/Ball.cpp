#include "Ball.h"

// Constructor implementation
Ball::Ball(double x, double y, double radius)
    : x_(x), y_(y), velocity_x_(0.0), velocity_y_(0.0), radius_(radius) {}

// Move the ball by updating its position based on velocity
void Ball::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
}

// Update the ball's position with a time delta for smooth movement
void Ball::update_position(double dt) {
    x_ += velocity_x_ * dt;
    y_ += velocity_y_ * dt;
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
void Ball::set_x(double x) {
    x_ = x;
}

void Ball::set_y(double y) {
    y_ = y;
}

void Ball::set_velocity_x(double vx) {
    velocity_x_ = vx;
}

void Ball::set_velocity_y(double vy) {
    velocity_y_ = vy;
}

// Bounce the ball horizontally (reverse x velocity)
void Ball::bounce_horizontal() {
    velocity_x_ = -velocity_x_;
}

// Bounce the ball vertically (reverse y velocity)
void Ball::bounce_vertical() {
    velocity_y_ = -velocity_y_;
}