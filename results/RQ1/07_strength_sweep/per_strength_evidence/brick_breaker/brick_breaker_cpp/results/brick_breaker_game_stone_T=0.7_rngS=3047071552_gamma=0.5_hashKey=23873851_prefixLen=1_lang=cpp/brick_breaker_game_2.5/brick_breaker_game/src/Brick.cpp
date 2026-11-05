#include "Brick.h"

Brick::Brick(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height), alive_(true) {}

void Brick::destroy() {
    alive_ = false;
}

bool Brick::isAlive() const {
    return alive_;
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