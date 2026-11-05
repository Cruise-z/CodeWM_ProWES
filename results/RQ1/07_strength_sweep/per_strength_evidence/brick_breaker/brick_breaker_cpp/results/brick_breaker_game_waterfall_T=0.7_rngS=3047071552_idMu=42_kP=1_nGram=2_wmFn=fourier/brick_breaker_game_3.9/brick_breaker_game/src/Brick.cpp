#include "Brick.h"

const float Brick::kDefaultWidth = 100.0f;
const float Brick::kDefaultHeight = 20.0f;

Brick::Brick()
    : x_(0.0f),
      y_(0.0f),
      width_(kDefaultWidth),
      height_(kDefaultHeight),
      destroyed_(false) {}

void Brick::destroy() {
    destroyed_ = true;
}

bool Brick::is_destroyed() const {
    return destroyed_;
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

void Brick::set_position(float x, float y) {
    x_ = x;
    y_ = y;
}

void Brick::set_size(float width, float height) {
    width_ = width;
    height_ = height;
}