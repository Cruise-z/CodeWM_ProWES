#include "Paddle.h"

Paddle::Paddle(float x, float y, float width, float height, float speed)
    : x_(x), y_(y), width_(width), height_(height), speed_(speed) {}

void Paddle::moveUp() {
    y_ -= speed_;
}

void Paddle::moveDown() {
    y_ += speed_;
}

void Paddle::reset() {
    x_ = 0.0f;
    y_ = 0.0f;
    width_ = 10.0f;
    height_ = 50.0f;
    speed_ = 5.0f;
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

float Paddle::getSpeed() const {
    return speed_;
}

void Paddle::setX(float x) {
    x_ = x;
}

void Paddle::setY(float y) {
    y_ = y;
}

void Paddle::setWidth(float width) {
    width_ = width;
}

void Paddle::setHeight(float height) {
    height_ = height;
}

void Paddle::setSpeed(float speed) {
    speed_ = speed;
}