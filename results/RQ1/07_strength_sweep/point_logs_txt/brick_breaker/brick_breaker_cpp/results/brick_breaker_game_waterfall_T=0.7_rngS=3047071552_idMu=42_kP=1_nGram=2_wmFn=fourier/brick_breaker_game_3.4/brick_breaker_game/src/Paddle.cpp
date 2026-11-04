#include "Paddle.h"
#include <algorithm>

const float kDefaultPaddleWidth = 100.0f;
const float kDefaultPaddleHeight = 20.0f;
const float kDefaultPaddleSpeed = 5.0f;

Paddle::Paddle()
    : x_(0.0f),
      y_(0.0f),
      width_(kDefaultPaddleWidth),
      height_(kDefaultPaddleHeight),
      speed_(kDefaultPaddleSpeed) {}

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