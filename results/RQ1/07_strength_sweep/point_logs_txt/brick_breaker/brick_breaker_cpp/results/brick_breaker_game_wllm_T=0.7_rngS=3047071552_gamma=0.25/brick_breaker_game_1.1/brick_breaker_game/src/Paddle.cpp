#include "Paddle.h"

// Constructor with default values
Paddle::Paddle(int x, int y, int width, int height)
    : x_(x),
      y_(y),
      width_(width),
      height_(height) {}

// Move the paddle left
void Paddle::moveLeft() {
    x_ -= 10;
}

// Move the paddle right
void Paddle::moveRight() {
    x_ += 10;
}

// Getters for paddle position
int Paddle::getX() const {
    return x_;
}

int Paddle::getY() const {
    return y_;
}

// Getters for paddle dimensions
int Paddle::getWidth() const {
    return width_;
}

int Paddle::getHeight() const {
    return height_;
}