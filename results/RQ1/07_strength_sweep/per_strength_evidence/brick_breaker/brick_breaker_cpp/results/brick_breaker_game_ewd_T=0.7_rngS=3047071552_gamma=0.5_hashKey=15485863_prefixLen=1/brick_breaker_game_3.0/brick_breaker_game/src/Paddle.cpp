#include "Paddle.h"

Paddle::Paddle(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height) {}

void Paddle::move(int delta_x) {
    x_ += delta_x;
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
    return width_;
}

int Paddle::getHeight() const {
    return height_;
}