#include "Brick.h"

Brick::Brick()
    : x_(kDefaultX_),
      y_(kDefaultY_),
      width_(kDefaultWidth_),
      height_(kDefaultHeight_),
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

void Brick::setX(float x) {
    x_ = x;
}

void Brick::setY(float y) {
    y_ = y;
}

float Brick::getWidth() const {
    return width_;
}

float Brick::getHeight() const {
    return height_;
}