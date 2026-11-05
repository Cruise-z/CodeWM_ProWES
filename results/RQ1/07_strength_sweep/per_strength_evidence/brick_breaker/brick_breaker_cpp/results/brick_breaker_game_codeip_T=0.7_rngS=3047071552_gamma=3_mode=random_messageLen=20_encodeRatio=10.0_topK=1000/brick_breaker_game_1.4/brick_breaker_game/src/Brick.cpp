#include "Brick.h"
#include <utility>

Brick::Brick(float x, float y, float w, float h)
    : position(x, y), width(w), height(h), alive(true) {}

void Brick::destroy() {
    alive = false;
}

bool Brick::isAlive() const {
    return alive;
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