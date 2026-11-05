#include "Paddle.h"

// Constructor implementation
Paddle::Paddle(int x, int y, int width, int height, int speed)
    : x_(x), y_(y), width_(width), height_(height), speed_(speed) {}

// Move the paddle up
void Paddle::moveUp() {
    y_ -= speed_;
}

// Move the paddle down
void Paddle::moveDown() {
    y_ += speed_;
}

// Get the current x position
int Paddle::getX() const {
    return x_;
}

// Get the current y position
int Paddle::getY() const {
    return y_;
}

// Get the paddle width
int Paddle::getWidth() const {
    return width_;
}

// Get the paddle height
int Paddle::getHeight() const {
    return height_;
}