#include "Paddle.h"

Paddle::Paddle()
    : x_(0.0f), y_(0.0f), width_(100.0f), height_(20.0f), speed_(5.0f) {}

Paddle::Paddle(float x, float y, float width, float height, float speed)
    : x_(x), y_(y), width_(width), height_(height), speed_(speed) {}

float Paddle::getX() const {
    return x_;
}

float Paddle::getY() const {
    return y_;
}

float Paddle::getWidth() const {
    return width_;
}

float Paddle::getHeight() const {
    return height_;
}

float Paddle::getSpeed() const {
    return speed_;
}

void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

void Paddle::moveLeft() {
    x_ -= speed_;
}

void Paddle::moveRight() {
    x_ += speed_;
}

bool Paddle::collidesWithX(float x) const {
    return x >= x_ && x <= x_ + width_;
}

bool Paddle::collidesWithY(float y) const {
    return y >= y_ && y <= y_ + height_;
}