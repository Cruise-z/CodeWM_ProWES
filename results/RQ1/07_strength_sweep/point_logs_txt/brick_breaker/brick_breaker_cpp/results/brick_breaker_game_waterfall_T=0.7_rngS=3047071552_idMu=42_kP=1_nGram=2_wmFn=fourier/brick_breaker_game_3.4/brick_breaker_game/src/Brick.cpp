#include "Brick.h"

const float kDefaultBrickWidth = 75.0f;
const float kDefaultBrickHeight = 20.0f;

Brick::Brick()
    : x_(0.0f),
      y_(0.0f),
      width_(kDefaultBrickWidth),
      height_(kDefaultBrickHeight),
      is_destroyed_(false) {}

void Brick::destroy() {
    is_destroyed_ = true;
}

void Brick::reset() {
    is_destroyed_ = false;
    x_ = 0.0f;
    y_ = 0.0f;
}

float Brick::get_x() const {
    return x_;
}

float Brick::get_y() const {
    return y_;
}

float Brick::get_width() const {
    return width_;
}

float Brick::get_height() const {
    return height_;
}

bool Brick::is_destroyed() const {
    return is_destroyed_;
}

void Brick::set_position(float x, float y) {
    x_ = x;
    y_ = y;
}

void Brick::set_size(float width, float height) {
    width_ = width;
    height_ = height;
}