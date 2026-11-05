#include "Paddle.h"

// Constructor implementation with default values
Paddle::Paddle(float x, float y, float width, float height, float speed)
    : x_(x), y_(y), width_(width), height_(height), speed_(speed) {}

// Getters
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

// Setters
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

void Paddle::setSize(float width, float height) {
    width_ = width;
    height_ = height;
}

void Paddle::setSpeed(float speed) {
    speed_ = speed;
}

// Movement logic
void Paddle::moveLeft() {
    x_ -= speed_;
}

void Paddle::moveRight() {
    x_ += speed_;
}