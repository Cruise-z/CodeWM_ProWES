#include "Paddle.h"

// Constructor implementation
Paddle::Paddle(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height), velocity_(5.0f) {}

// Move the paddle upward
void Paddle::moveUp() {
    y_ -= velocity_;
}

// Move the paddle downward
void Paddle::moveDown() {
    y_ += velocity_;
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

float Paddle::getVelocity() const {
    return velocity_;
}

// Setters
void Paddle::setX(float x) {
    x_ = x;
}

void Paddle::setY(float y) {
    y_ = y;
}

void Paddle::setVelocity(float v) {
    velocity_ = v;
}