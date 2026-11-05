#include "Paddle.h"

// Constructor implementation with default values
Paddle::Paddle(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height) {}

// Getter implementations
int Paddle::getX() const {
    return x_;
}

int Paddle::getY() const {
    return y_;
}

int Paddle::getWidth() const {
    return width_;
}

int Paddle::getHeight() const {
    return height_;
}

// Setter implementations
void Paddle::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

// Move the paddle by updating its x position
void Paddle::move(int deltaX) {
    x_ += deltaX;
}