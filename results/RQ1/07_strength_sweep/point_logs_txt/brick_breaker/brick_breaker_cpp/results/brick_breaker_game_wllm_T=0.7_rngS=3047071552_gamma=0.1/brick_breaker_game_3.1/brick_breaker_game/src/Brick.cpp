#include "Brick.h"

Brick::Brick(float x, float y)
    : x_(x),
      y_(y),
      width_(default_width_),
      height_(default_height_),
      destroyed_(false) {}

Brick::~Brick() = default;

void Brick::destroy() {
    destroyed_ = true;
}

bool Brick::isDestroyed() const {
    return destroyed_;
}

float Brick::getX() const {
    return x_;
}

float Brick::getY() const {
    return y_;
}

float Brick::getWidth() const {
    return width_;
}

float Brick::getHeight() const {
    return height_;
}

void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}