#include "Brick.h"

Brick::Brick() : x_(0), y_(0), is_destroyed_(false) {}

Brick::~Brick() = default;

bool Brick::isDestroyed() const {
    return is_destroyed_;
}

void Brick::destroy() {
    is_destroyed_ = true;
}

void Brick::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

int Brick::getX() const {
    return x_;
}

int Brick::getY() const {
    return y_;
}

int Brick::getWidth() const {
    return kWidth;
}

int Brick::getHeight() const {
    return kHeight;
}