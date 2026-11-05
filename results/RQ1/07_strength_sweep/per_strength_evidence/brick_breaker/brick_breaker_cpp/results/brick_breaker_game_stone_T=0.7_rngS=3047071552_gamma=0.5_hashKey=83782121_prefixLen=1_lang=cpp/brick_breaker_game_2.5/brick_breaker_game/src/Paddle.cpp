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

// Get the speed of the paddle
int Paddle::getSpeed() const {
    return speed_;
}