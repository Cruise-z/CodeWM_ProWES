#include "Ball.h"

// Constructor implementation
Ball::Ball(float x, float y, float radius)
    : x_(x), y_(y), velocity_x_(0.0f), velocity_y_(0.0f), radius_(radius) {}

// Move the ball by updating its position based on velocity
void Ball::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
}

// Update the ball's position (placeholder for more complex physics)
void Ball::update_position() {
    // In a more complex implementation, this could include gravity,
    // friction, or other physics calculations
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
    // Simple axis-aligned bounding box collision detection
    return (x_ - radius_ < paddle_x + paddle_width &&
            x_ + radius_ > paddle_x &&
            y_ - radius_ < paddle_y + paddle_height &&
            y_ + radius_ > paddle_y);
}

// Check if the ball is colliding with a brick
bool Ball::is_colliding_with_brick(float brick_x, float brick_y, float brick_width, float brick_height) const {
    // Simple axis-aligned bounding box collision detection
    return (x_ - radius_ < brick_x + brick_width &&
            x_ + radius_ > brick_x &&
            y_ - radius_ < brick_y + brick_height &&
            y_ + radius_ > brick_y);
}