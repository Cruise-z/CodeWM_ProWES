#include "Paddle.h"

Paddle::Paddle(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height) {}

void Paddle::moveLeft() {
    x_ -= 10;
}

void Paddle::moveRight() {
    x_ += 10;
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

void Paddle::setX(int x) {
    x_ = x;
}

void Paddle::setY(int y) {
    y_ = y;
}