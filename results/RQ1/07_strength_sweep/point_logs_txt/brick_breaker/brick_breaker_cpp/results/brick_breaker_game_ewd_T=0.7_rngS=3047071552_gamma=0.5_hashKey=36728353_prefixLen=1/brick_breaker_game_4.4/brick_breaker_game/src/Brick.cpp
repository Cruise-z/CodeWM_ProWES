#include "Brick.h"

Brick::Brick(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(false) {}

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

void Brick::setX(float x) {
    x_ = x;
}

void Brick::setY(float y) {
    y_ = y;
}

void Brick::setWidth(float width) {
    width_ = width;
}

void Brick::setHeight(float height) {
    height_ = height;
}