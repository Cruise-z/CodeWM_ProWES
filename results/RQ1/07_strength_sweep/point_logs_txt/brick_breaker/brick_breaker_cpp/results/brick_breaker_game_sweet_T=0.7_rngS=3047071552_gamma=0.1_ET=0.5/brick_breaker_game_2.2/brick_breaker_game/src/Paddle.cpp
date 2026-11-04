#include "Paddle.h"

Paddle::Paddle() : x_(0), y_(0) {}

Paddle::~Paddle() = default;

void Paddle::move(int deltaY) {
    y_ += deltaY;
}

void Paddle::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

int Paddle::getX() const {
    return x_;
}

int Paddle::getY() const {
    return y_;
}

int Paddle::getWidth() const {
    return kWidth;
}

int Paddle::getHeight() const {
    return kHeight;
}