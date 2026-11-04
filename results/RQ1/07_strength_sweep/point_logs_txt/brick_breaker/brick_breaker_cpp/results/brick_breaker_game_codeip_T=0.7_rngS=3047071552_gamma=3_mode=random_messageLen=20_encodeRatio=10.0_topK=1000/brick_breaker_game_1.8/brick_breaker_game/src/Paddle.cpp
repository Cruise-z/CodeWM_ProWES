#include "Paddle.h"

Paddle::Paddle(int x, int y, int width, int height, int speed)
    : x_(x), y_(y), width_(width), height_(height), speed_(speed) {}

void Paddle::moveLeft() {
    x_ -= speed_;
}

void Paddle::moveRight() {
    x_ += speed_;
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

int Paddle::getSpeed() const {
    return speed_;
}

void Paddle::setX(int x) {
    x_ = x;
}

void Paddle::setY(int y) {
    y_ = y;
}

void Paddle::setWidth(int width) {
    width_ = width;
}

void Paddle::setHeight(int height) {
    height_ = height;
}

void Paddle::setSpeed(int speed) {
    speed_ = speed;
}