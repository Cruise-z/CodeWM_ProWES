#include "Paddle.h"

Paddle::Paddle(int32_t x, int32_t y, int32_t width, int32_t height, int32_t speed)
    : x_(x), y_(y), width_(width), height_(height), speed_(speed) {}

void Paddle::moveLeft() {
    x_ -= speed_;
}

void Paddle::moveRight() {
    x_ += speed_;
}

void Paddle::setPosition(int32_t x, int32_t y) {
    x_ = x;
    y_ = y;
}

int32_t Paddle::getX() const {
    return x_;
}

int32_t Paddle::getY() const {
    return y_;
}

int32_t Paddle::getWidth() const {
    return width_;
}

int32_t Paddle::getHeight() const {
    return height_;
}

int32_t Paddle::getSpeed() const {
    return speed_;
}