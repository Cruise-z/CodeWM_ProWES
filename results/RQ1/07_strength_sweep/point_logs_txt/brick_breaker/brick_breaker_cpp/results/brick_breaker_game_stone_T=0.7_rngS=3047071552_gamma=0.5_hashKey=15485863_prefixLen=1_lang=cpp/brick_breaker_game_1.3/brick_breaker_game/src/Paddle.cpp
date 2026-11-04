#include "Paddle.h"

Paddle::Paddle(float x, float y, float width, float height)
    : x_(x),
      y_(y),
      width_(width),
      height_(height),
      velocity_(0.0f) {}

void Paddle::move_up() {
    y_ -= velocity_;
}

void Paddle::move_down() {
    y_ += velocity_;
}

void Paddle::update_position(float dt) {
    // Update position with delta time for smooth movement
    // Note: In a real game, you might want to add boundary checking
    y_ += velocity_ * dt;
}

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

void Paddle::set_x(float x) {
    x_ = x;
}

void Paddle::set_y(float y) {
    y_ = y;
}

void Paddle::set_velocity(float velocity) {
    velocity_ = velocity;
}

void Paddle::reset(float x, float y) {
    x_ = x;
    y_ = y;
    velocity_ = 0.0f;
}