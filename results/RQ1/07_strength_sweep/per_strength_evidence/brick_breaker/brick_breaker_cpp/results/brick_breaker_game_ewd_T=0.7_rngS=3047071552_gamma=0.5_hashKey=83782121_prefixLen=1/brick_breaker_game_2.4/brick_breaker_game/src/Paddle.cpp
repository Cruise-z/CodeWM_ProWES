#include "Paddle.h"

// Constructor implementation
Paddle::Paddle(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height) {}

// Move the paddle up by decreasing its y position
void Paddle::moveUp() {
    y_ -= 5;  // Move up by 5 units
}

// Move the paddle down by increasing its y position
void Paddle::moveDown() {
    y_ += 5;  // Move down by 5 units
}

// Get the current x position of the paddle
int Paddle::getX() const {
    return x_;
}

// Get the current y position of the paddle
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