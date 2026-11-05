#include "Paddle.h"

Paddle::Paddle() 
    : x_(350.0f), 
      y_(550.0f), 
      width_(100.0f), 
      height_(20.0f), 
      speed_(5.0f) {}

void Paddle::move_left() {
    x_ -= speed_;
}

void Paddle::move_right() {
    x_ += speed_;
}

void Paddle::reset() {
    x_ = 350.0f;
    y_ = 550.0f;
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