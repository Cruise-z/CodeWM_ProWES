#include "Brick.h"

Brick::Brick(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height), alive_(true) {}

void Brick::destroy() {
    alive_ = false;
}

bool Brick::isAlive() const {
    return alive_;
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
    return width_;
}

int Brick::getHeight() const {
    return height_;
}