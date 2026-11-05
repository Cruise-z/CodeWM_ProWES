#include "Paddle.h"

// Constructor implementation
Paddle::Paddle(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height) {}

// Move the paddle based on its velocity
void Paddle::move() {
    // In a real implementation, this might involve updating position based on input or AI logic
    // For now, we'll leave it as a placeholder
}

// Getters for paddle position
float Paddle::getX() const {
    return x_;
}

float Paddle::getY() const {
    return y_;
}

// Getters for paddle dimensions
float Paddle::getWidth() const {
    return width_;
}

float Paddle::getHeight() const {
    return height_;
}

// Setters for paddle position
void Paddle::setX(float x) {
    x_ = x;
}

void Paddle::setY(float y) {
    y_ = y;
}

// Setters for paddle dimensions
void Paddle::setWidth(float width) {
    width_ = width;
}

void Paddle::setHeight(float height) {
    height_ = height;
}