#include "Brick.h"

Brick::Brick(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(false) {}

void Brick::destroy() {
    destroyed_ = true;
}

bool Brick::isDestroyed() const {
    return destroyed_;
}

// Getters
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

// Setters
void Brick::setX(int x) {
    x_ = x;
}

void Brick::setY(int y) {
    y_ = y;
}

void Brick::setWidth(int width) {
    width_ = width;
}

void Brick::setHeight(int height) {
    height_ = height;
}