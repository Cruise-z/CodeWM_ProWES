#include "Paddle.h"

// Constructor with default values
Paddle::Paddle(float x, float y, float width, float height, float speed)
    : x_(x), y_(y), width_(width), height_(height), speed_(speed) {}

// Move the paddle left
void Paddle::moveLeft() {
    x_ -= speed_;
}

// Move the paddle right
void Paddle::moveRight() {
    x_ += speed_;
}

// Getters for paddle properties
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

// Setters for paddle properties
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