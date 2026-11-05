#include "Brick.h"

// Constructor implementation with default values
Brick::Brick(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(false) {}

// Getter implementations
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

bool Brick::isDestroyed() const {
    return destroyed_;
}

// Setter implementations
void Brick::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

void Brick::setSize(int width, int height) {
    width_ = width;
    height_ = height;
}

// Brick state management implementation
void Brick::destroy() {
    destroyed_ = true;
}

void Brick::restore() {
    destroyed_ = false;
}