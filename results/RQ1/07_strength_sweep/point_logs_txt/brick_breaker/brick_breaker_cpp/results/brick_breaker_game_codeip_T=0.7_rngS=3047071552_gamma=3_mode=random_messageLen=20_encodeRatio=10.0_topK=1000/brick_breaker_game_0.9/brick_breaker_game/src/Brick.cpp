#include "Brick.h"

Brick::Brick(int x, int y)
    : x_(x),
      y_(y),
      width_(80),   // Default brick width
      height_(20),  // Default brick height
      destroyed_(false) {
}

int Brick::getPositionX() const {
    return x_;
}

int Brick::getPositionY() const {
    return y_;
}

void Brick::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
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

void Brick::destroy() {
    destroyed_ = true;
}