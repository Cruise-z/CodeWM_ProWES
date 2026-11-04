#include "Brick.h"

Brick::Brick() 
    : x_(0.0),
      y_(0.0),
      width_(50.0),
      height_(20.0),
      destroyed_(false) {}

void Brick::destroy() {
    destroyed_ = true;
}

bool Brick::isDestroyed() const {
    return destroyed_;
}

double Brick::getX() const {
    return x_;
}

double Brick::getY() const {
    return y_;
}

double Brick::getWidth() const {
    return width_;
}

double Brick::getHeight() const {
    return height_;
}

void Brick::setPosition(double x, double y) {
    x_ = x;
    y_ = y;
}

void Brick::reset() {
    x_ = 0.0;
    y_ = 0.0;
    destroyed_ = false;
}