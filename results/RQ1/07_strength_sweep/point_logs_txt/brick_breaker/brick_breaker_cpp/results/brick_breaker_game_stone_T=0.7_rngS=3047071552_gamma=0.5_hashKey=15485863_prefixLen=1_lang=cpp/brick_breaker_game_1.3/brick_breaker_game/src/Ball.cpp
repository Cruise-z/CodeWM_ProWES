#include "Ball.h"

Ball::Ball(float x, float y, float radius) 
    : x_(x), 
      y_(y), 
      velocity_x_(0.0f), 
      velocity_y_(0.0f), 
      radius_(radius) {}

void Ball::move() {
    // Move the ball based on its velocity
    x_ += velocity_x_;
    y_ += velocity_y_;
}

void Ball::update_position(float dt) {
    // Update position with delta time for smooth movement
    x_ += velocity_x_ * dt;
    y_ += velocity_y_ * dt;
}

float Ball::get_x() const {
    return x_;
}

float Ball::get_y() const {
    return y_;
}

float Ball::get_radius() const {
    return radius_;
}

float Ball::get_velocity_x() const {
    return velocity_x_;
}

float Ball::get_velocity_y() const {
    return velocity_y_;
}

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

void Ball::bounce_x() {
    velocity_x_ = -velocity_x_;
}

void Ball::bounce_y() {
    velocity_y_ = -velocity_y_;
}

void Ball::reset(float x, float y) {
    x_ = x;
    y_ = y;
    velocity_x_ = 0.0f;
    velocity_y_ = 0.0f;
}