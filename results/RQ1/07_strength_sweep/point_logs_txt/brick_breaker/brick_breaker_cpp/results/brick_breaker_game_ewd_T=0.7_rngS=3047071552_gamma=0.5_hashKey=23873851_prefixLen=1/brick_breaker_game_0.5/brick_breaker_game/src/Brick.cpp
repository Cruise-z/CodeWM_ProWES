#include "Brick.h"

Brick::Brick(float x, float y)
    : x_(x),
      y_(y),
      width_(kDefaultWidth_),
      height_(kDefaultHeight_),
      destroyed_(false) {}

Brick::~Brick() = default;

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

bool Brick::isDestroyed() const {
    return destroyed_;
}

void Brick::destroy() {
    destroyed_ = true;
}

void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

void Brick::setDimensions(float width, float height) {
    width_ = width;
    height_ = height;
}