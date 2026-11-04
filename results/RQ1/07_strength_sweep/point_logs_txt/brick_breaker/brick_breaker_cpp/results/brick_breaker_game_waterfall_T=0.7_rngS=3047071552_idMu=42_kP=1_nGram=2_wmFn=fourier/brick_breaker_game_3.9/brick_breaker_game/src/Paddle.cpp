#include "Paddle.h"
#include <algorithm>

const float Paddle::kDefaultWidth = 100.0f;
const float Paddle::kDefaultHeight = 20.0f;
const float Paddle::kDefaultSpeed = 5.0f;

Paddle::Paddle()
    : x_(0.0f),
      y_(0.0f),
      width_(kDefaultWidth),
      height_(kDefaultHeight),
      speed_(kDefaultSpeed) {}

void Paddle::move_left() {
    x_ -= speed_;
}

void Paddle::move_right() {
    x_ += speed_;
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

void Paddle::set_size(float width, float height) {
    width_ = width;
    height_ = height;
}