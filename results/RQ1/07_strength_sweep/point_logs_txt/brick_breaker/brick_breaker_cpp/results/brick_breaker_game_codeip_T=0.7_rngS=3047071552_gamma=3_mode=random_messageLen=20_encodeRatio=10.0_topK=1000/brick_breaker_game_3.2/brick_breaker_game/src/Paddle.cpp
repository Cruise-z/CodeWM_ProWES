#include "Paddle.h"

Paddle::Paddle()
    : x_(0.0f),
      y_(0.0f),
      width_(100.0f),
      height_(20.0f) {}

Paddle::~Paddle() = default;

std::string Paddle::move() {
    // In a real implementation, this would move the paddle based on input
    // For now, we'll just return a status message
    return "Paddle moved";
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