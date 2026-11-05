#include "Paddle.h"

// Constructor with default values
Paddle::Paddle(double x, double y, double width, double height) 
    : x_(x), y_(y), width_(width), height_(height), velocity_(5.0) {}

// Move the paddle based on its velocity
void Paddle::move() {
    y_ += velocity_;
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
void Paddle::set_position(double x, double y) {
    x_ = x;
    y_ = y;
}

void Paddle::set_velocity(double velocity) {
    velocity_ = velocity;
}

void Paddle::set_size(double width, double height) {
    width_ = width;
    height_ = height;
}

// Reset paddle to initial state
void Paddle::reset() {
    x_ = 0.0;
    y_ = 0.0;
    width_ = 10.0;
    height_ = 50.0;
    velocity_ = 5.0;
}