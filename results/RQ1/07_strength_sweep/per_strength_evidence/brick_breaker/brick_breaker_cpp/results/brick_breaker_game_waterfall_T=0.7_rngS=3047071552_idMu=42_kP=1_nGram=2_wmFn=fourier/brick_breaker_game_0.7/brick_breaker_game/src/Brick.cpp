#include "Brick.h"

Brick::Brick()
    : x_(0.0f), 
      y_(0.0f),
      destroyed_(false) {}

Brick::Brick(float x, float y)
    : x_(x), 
      y_(y),
      destroyed_(false) {}

Brick::~Brick() = default;

void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

float Brick::getX() const {
    return x_;
}

float Brick::getY() const {
    return y_;
}

float Brick::getWidth() const {
    return WIDTH_;
}

float Brick::getHeight() const {
    return HEIGHT_;
}

bool Brick::isDestroyed() const {
    return destroyed_;
}

void Brick::destroy() {
    destroyed_ = true;
}