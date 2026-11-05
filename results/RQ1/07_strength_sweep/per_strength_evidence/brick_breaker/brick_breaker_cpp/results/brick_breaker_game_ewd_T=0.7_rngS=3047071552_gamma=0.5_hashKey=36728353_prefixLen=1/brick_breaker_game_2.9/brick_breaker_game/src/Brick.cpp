#include "Brick.h"

Brick::Brick(float x, float y, float w, float h)
    : position(x, y), width(w), height(h), destroyed(false) {}

void Brick::destroy() {
    destroyed = true;
}

void Brick::setPosition(float x, float y) {
    position.first = x;
    position.second = y;
}

std::pair<float, float> Brick::getPosition() const {
    return position;
}

float Brick::getWidth() const {
    return width;
}

float Brick::getHeight() const {
    return height;
}

bool Brick::isDestroyed() const {
    return destroyed;
}