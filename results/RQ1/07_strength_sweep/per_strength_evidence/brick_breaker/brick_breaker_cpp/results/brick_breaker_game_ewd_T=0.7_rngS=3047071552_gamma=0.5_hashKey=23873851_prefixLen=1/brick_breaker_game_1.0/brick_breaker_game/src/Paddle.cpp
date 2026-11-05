#include "Paddle.h"

// Constructor implementation
Paddle::Paddle(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height) {}

// Move the paddle horizontally
void Paddle::move(int direction) {
    // Assuming direction > 0 moves right, direction < 0 moves left
    x_ += direction;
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