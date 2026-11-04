#include "Paddle.h"

Paddle::Paddle(float x, float y)
    : x_(x),
      y_(y),
      width_(default_width_),
      height_(default_height_) {}

Paddle::~Paddle() = default;

void Paddle::moveLeft(float distance) {
    x_ -= distance;
    if (x_ < left_edge_limit_ + width_ / 2) {
        x_ = left_edge_limit_ + width_ / 2;
    }
}

void Paddle::moveRight(float distance) {
    x_ += distance;
    if (x_ > right_edge_limit_ - width_ / 2) {
        x_ = right_edge_limit_ - width_ / 2;
    }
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

void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

bool Paddle::isAtLeftEdge() const {
    return x_ <= left_edge_limit_ + width_ / 2;
}

bool Paddle::isAtRightEdge() const {
    return x_ >= right_edge_limit_ - width_ / 2;
}