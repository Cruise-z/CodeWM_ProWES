#include "Paddle.h"
#include <algorithm>

Paddle::Paddle(float x, float y)
    : x_(x),
      y_(y),
      width_(kDefaultWidth),
      height_(kDefaultHeight),
      speed_(kDefaultSpeed) {}

void Paddle::move_left() {
    x_ -= speed_;
    // Prevent paddle from moving off the left side of the screen
    x_ = std::max(0.0f, x_);
}

void Paddle::move_right() {
    x_ += speed_;
    // Prevent paddle from moving off the right side of the screen
    // Assuming screen width is about 400 units for this demo
    x_ = std::min(300.0f, x_);
}

void Paddle::reset() {
    x_ = 0.0f;
    y_ = 0.0f;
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

void Paddle::set_position(float x, float y) {
    x_ = x;
    y_ = y;
}

void Paddle::set_speed(float speed) {
    speed_ = speed;
}