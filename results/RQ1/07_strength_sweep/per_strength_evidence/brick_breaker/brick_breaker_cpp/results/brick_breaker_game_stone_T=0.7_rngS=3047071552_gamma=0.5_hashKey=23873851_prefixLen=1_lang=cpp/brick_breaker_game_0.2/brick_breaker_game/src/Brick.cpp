#include "Brick.h"

Brick::Brick() 
    : x_(100.0f), 
      y_(100.0f), 
      width_(80.0f), 
      height_(30.0f),
      destroyed_(false) {}

Brick::Brick(float x, float y, float width, float height)
    : x_(x), 
      y_(y), 
      width_(width), 
      height_(height),
      destroyed_(false) {}

Brick::~Brick() = default;

bool Brick::isDestroyed() const {
    return destroyed_;
}

void Brick::destroy() {
    destroyed_ = true;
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