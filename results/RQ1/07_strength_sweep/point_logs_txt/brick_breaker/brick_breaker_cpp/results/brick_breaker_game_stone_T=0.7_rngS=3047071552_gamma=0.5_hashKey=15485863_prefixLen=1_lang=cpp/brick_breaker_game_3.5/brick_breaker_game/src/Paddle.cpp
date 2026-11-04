#include "Paddle.h"

// Constructor with default values
Paddle::Paddle(double x, double y, double width, double height, double velocity)
    : x_(x), y_(y), width_(width), height_(height), velocity_(velocity) {}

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

double Paddle::get_velocity() const {
    return velocity_;
}

// Setters
void Paddle::set_x(double x) {
    x_ = x;
}

void Paddle::set_y(double y) {
    y_ = y;
}

void Paddle::set_width(double width) {
    width_ = width;
}

void Paddle::set_height(double height) {
    height_ = height;
}

void Paddle::set_velocity(double velocity) {
    velocity_ = velocity;
}

// Movement functions
void Paddle::move_left() {
    x_ -= velocity_;
}

void Paddle::move_right() {
    x_ += velocity_;
}