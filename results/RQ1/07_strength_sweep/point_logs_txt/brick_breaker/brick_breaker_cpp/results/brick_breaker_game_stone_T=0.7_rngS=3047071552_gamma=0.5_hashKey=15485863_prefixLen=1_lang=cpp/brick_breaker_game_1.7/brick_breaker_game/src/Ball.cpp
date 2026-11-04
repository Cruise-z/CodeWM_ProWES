#include "Ball.h"
#include <cmath>

// Constructor with default values
Ball::Ball(double x, double y, double velocity_x, double velocity_y, double radius)
    : x_(x), y_(y), velocity_x_(velocity_x), velocity_y_(velocity_y), radius_(radius) {}

// Getters
double Ball::get_x() const {
    return x_;
}

double Ball::get_y() const {
    return y_;
}

double Ball::get_velocity_x() const {
    return velocity_x_;
}

double Ball::get_velocity_y() const {
    return velocity_y_;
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

void Ball::set_velocity_x(double velocity_x) {
    velocity_x_ = velocity_x;
}

void Ball::set_velocity_y(double velocity_y) {
    velocity_y_ = velocity_y;
}

void Ball::set_radius(double radius) {
    radius_ = radius;
}

// Move the ball based on its velocity
void Ball::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
}

// Reverse the horizontal velocity
void Ball::reverse_horizontal_velocity() {
    velocity_x_ = -velocity_x_;
}

// Reverse the vertical velocity
void Ball::reverse_vertical_velocity() {
    velocity_y_ = -velocity_y_;
}