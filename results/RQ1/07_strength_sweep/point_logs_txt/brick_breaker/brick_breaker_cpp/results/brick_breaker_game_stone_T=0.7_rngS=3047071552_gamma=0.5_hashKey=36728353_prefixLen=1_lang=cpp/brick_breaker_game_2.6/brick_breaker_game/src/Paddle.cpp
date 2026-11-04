#include "Paddle.h"

Paddle::Paddle(float x, float y, float width, float height, float speed)
    : x_(x), y_(y), width_(width), height_(height), speed_(speed) {}

void Paddle::moveLeft() {
    x_ -= speed_;
}

void Paddle::moveRight() {
    x_ += speed_;
}

void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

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

void Paddle::setSpeed(float speed) {
    speed_ = speed;
}

float Paddle::getSpeed() const {
    return speed_;
}