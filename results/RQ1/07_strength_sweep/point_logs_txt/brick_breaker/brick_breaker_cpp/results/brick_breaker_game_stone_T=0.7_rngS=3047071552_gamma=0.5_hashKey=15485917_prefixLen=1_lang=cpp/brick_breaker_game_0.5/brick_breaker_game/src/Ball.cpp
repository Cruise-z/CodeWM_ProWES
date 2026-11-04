#include "Ball.h"

// Constructor implementation
Ball::Ball(float x, float y, float radius)
    : x_(x),
      y_(y),
      velocity_x_(0.0f),
      velocity_y_(0.0f),
      radius_(radius) {}

// Move the ball by updating its position based on velocity
void Ball::move() {
    update_position();
}

// Update the ball's position based on its velocity
void Ball::update_position() {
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

float Ball::get_velocity_x() const {
    return velocity_x_;
}

float Ball::get_velocity_y() const {
    return velocity_y_;
}

// Setters
void Ball::set_x(float x) {
    x_ = x;
}

void Ball::set_y(float y) {
    y_ = y;
}

void Ball::set_velocity_x(float velocity_x) {
    velocity_x_ = velocity_x;
}

void Ball::set_velocity_y(float velocity_y) {
    velocity_y_ = velocity_y;
}

void Ball::set_radius(float radius) {
    radius_ = radius;
}

// Check if the ball is colliding with a paddle
bool Ball::is_colliding_with_paddle(float paddle_x, float paddle_y, float paddle_width, float paddle_height) const {
    // Check if ball's center is within paddle boundaries
    return (x_ + radius_ >= paddle_x && 
            x_ - radius_ <= paddle_x + paddle_width &&
            y_ + radius_ >= paddle_y && 
            y_ - radius_ <= paddle_y + paddle_height);
}

// Check if the ball is colliding with a brick
bool Ball::is_colliding_with_brick(float brick_x, float brick_y, float brick_width, float brick_height) const {
    // Check if ball's center is within brick boundaries
    return (x_ + radius_ >= brick_x && 
            x_ - radius_ <= brick_x + brick_width &&
            y_ + radius_ >= brick_y && 
            y_ - radius_ <= brick_y + brick_height);
}