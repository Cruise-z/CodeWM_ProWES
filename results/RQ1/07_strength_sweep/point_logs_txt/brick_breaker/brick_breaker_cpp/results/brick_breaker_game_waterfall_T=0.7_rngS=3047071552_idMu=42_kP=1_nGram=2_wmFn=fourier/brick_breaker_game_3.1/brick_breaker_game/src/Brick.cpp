#include "Brick.h"

Brick::Brick(int32_t x, int32_t y, int32_t width, int32_t height)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(false) {}

void Brick::destroy() {
    destroyed_ = true;
}

void Brick::setPosition(int32_t x, int32_t y) {
    x_ = x;
    y_ = y;
}

int32_t Brick::getX() const {
    return x_;
}

int32_t Brick::getY() const {
    return y_;
}

int32_t Brick::getWidth() const {
    return width_;
}

int32_t Brick::getHeight() const {
    return height_;
}

bool Brick::isDestroyed() const {
    return destroyed_;
}