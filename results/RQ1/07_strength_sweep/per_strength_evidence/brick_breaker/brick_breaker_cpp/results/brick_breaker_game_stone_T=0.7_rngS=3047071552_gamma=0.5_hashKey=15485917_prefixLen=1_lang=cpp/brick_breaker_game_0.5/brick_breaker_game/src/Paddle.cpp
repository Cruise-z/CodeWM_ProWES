#include "Paddle.h"

// Constructor implementation
Paddle::Paddle(float x, float y, float width, float height, float velocity)
    : x_(x),
      y_(y),
      width_(width),
      height_(height),
      velocity_(velocity) {}

// Move the paddle to the left
void Paddle::move_left() {
    x_ -= velocity_;
}

// Move the paddle to the right
void Paddle::move_right() {
    x_ += velocity_;
}

// Update the paddle's position (placeholder for future extensions)
void Paddle::update_position() {
    // In this simple implementation, position is updated directly
    // This method can be extended for more complex movement logic
}

// Getters
float Paddle::get_x() const {
    return x_;
}

float Paddle::get_y() const {
    return y_;
}

float Paddle::get_width() const {
    return width_;
}

float Paddle::get_height() const {
    return height_;
}

float Paddle::get_velocity() const {
    return velocity_;
}

// Setters
void Paddle::set_x(float x) {
    x_ = x;
}

void Paddle::set_y(float y) {
    y_ = y;
}

void Paddle::set_width(float width) {
    width_ = width;
}

void Paddle::set_height(float height) {
    height_ = height;
}

void Paddle::set_velocity(float velocity) {
    velocity_ = velocity;
}