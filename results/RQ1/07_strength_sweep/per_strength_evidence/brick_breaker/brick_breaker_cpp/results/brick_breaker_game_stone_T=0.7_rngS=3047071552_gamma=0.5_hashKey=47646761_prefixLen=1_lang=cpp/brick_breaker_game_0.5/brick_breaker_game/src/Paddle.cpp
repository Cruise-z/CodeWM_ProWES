#include "Paddle.h"

// Constructor implementation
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

// Movement
void Paddle::moveLeft() {
    x_ -= speed_;
}

void Paddle::moveRight() {
    x_ += speed_;
}

// Reset paddle to center
void Paddle::reset() {
    x_ = 350.0f;
    y_ = 550.0f;
    width_ = 100.0f;
    height_ = 20.0f;
    speed_ = 5.0f;
}