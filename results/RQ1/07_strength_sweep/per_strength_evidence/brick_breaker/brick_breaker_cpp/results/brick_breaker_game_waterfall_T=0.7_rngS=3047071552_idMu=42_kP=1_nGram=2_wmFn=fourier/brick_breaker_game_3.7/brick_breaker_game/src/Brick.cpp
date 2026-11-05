#include "Brick.h"

Brick::Brick() 
    : x_(0.0f), 
      y_(0.0f), 
      width_(80.0f), 
      height_(20.0f), 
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