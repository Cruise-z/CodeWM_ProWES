#include "Brick.h"

Brick::Brick(float x, float y) : x_(x), y_(y), destroyed_(false) {}

Brick::~Brick() = default;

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