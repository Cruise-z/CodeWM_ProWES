#include "Brick.h"

Brick::Brick()
    : x_(0.0f),
      y_(0.0f),
      width_(50.0f),
      height_(20.0f),
      alive_(true) {}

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

bool Brick::isAlive() const {
    return alive_;
}

void Brick::destroy() {
    alive_ = false;
}

void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}