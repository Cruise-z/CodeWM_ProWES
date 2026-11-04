#include "Brick.h"

Brick::Brick(float x, float y, float width, float height)
    : x_(x), 
      y_(y), 
      width_(width), 
      height_(height),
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