#include "Paddle.h"

// Constructor implementation with default values
Paddle::Paddle(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height), velocity_(0.0f) {}

// Move the paddle based on its velocity
void Paddle::move() {
    y_ += velocity_;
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

// Setters
void Paddle::set_position(float x, float y) {
    x_ = x;
    y_ = y;
}

void Paddle::set_velocity(float v) {
    velocity_ = v;
}

// Reset paddle to initial position
void Paddle::reset() {
    x_ = 0.0f;
    y_ = 0.0f;
    velocity_ = 0.0f;
}