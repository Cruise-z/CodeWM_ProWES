#include "Paddle.h"

// Constructor implementation with default values
Paddle::Paddle(float x, float y, float width, float height, float speed)
    : x_(x), y_(y), width_(width), height_(height), speed_(speed) {}

// Move the paddle up
void Paddle::moveUp() {
    y_ -= speed_;
}

// Move the paddle down
void Paddle::moveDown() {
    y_ += speed_;
}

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

// Setters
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