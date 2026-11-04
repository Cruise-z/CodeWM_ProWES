#include "Paddle.h"

Paddle::Paddle(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height), velocity_(5.0f) {}

void Paddle::moveLeft() {
    x_ -= velocity_;
}

void Paddle::moveRight() {
    x_ += velocity_;
}

void Paddle::updatePosition(float x, float y) {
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

float Paddle::getVelocity() const {
    return velocity_;
}

void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

void Paddle::setVelocity(float velocity) {
    velocity_ = velocity;
}