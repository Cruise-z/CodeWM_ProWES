#include "Paddle.h"

// Constructor implementation
Paddle::Paddle(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height) {}

// Move the paddle left by decreasing its X position
void Paddle::moveLeft() {
    x_ -= 10;
}

// Move the paddle right by increasing its X position
void Paddle::moveRight() {
    x_ += 10;
}

// Get the current X position of the paddle
int Paddle::getX() const {
    return x_;
}

// Get the current Y position of the paddle
int Paddle::getY() const {
    return y_;
}

// Get the width of the paddle
int Paddle::getWidth() const {
    return width_;
}

// Get the height of the paddle
int Paddle::getHeight() const {
    return height_;
}