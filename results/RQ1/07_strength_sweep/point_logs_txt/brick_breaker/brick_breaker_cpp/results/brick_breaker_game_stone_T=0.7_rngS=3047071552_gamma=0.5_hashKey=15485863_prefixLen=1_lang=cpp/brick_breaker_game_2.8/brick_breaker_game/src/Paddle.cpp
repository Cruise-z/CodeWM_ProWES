#include "Paddle.h"

// Constructor implementation with default values
Paddle::Paddle(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height), velocity_x_(0.0f), max_speed_(5.0f) {}

// Move the paddle based on its velocity
void Paddle::move() {
    x_ += velocity_x_;
    
    // Keep paddle within screen boundaries
    if (x_ < 0) {
        x_ = 0;
    } else if (x_ + width_ > 800) {
        x_ = 800 - width_;
    }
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
void Paddle::set_x(float x) {
    x_ = x;
}

void Paddle::set_y(float y) {
    y_ = y;
}

void Paddle::set_velocity_x(float vx) {
    velocity_x_ = vx;
}

void Paddle::set_max_speed(float speed) {
    max_speed_ = speed;
}

// Reset paddle position
void Paddle::reset(float x, float y) {
    x_ = x;
    y_ = y;
    velocity_x_ = 0.0f;
}

// Methods for controlling paddle movement
void Paddle::move_left() {
    velocity_x_ = -max_speed_;
}

void Paddle::move_right() {
    velocity_x_ = max_speed_;
}

void Paddle::stop() {
    velocity_x_ = 0.0f;
}