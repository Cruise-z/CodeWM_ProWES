#include "Paddle.h"

// Constructor implementation
Paddle::Paddle(double x, double y, double width, double height)
    : x_(x), y_(y), width_(width), height_(height), velocity_(0.0) {}

// Move the paddle up
void Paddle::move_up() {
    y_ -= velocity_;
}

// Move the paddle down
void Paddle::move_down() {
    y_ += velocity_;
}

// Update the paddle's position with a time delta for smooth movement
void Paddle::update_position(double dt) {
    y_ += velocity_ * dt;
}

// Getters
double Paddle::get_x() const {
    return x_;
}

double Paddle::get_y() const {
    return y_;
}

double Paddle::get_width() const {
    return width_;
}

double Paddle::get_height() const {
    return height_;
}

// Setters
void Paddle::set_x(double x) {
    x_ = x;
}

void Paddle::set_y(double y) {
    y_ = y;
}

void Paddle::set_velocity(double velocity) {
    velocity_ = velocity;
}