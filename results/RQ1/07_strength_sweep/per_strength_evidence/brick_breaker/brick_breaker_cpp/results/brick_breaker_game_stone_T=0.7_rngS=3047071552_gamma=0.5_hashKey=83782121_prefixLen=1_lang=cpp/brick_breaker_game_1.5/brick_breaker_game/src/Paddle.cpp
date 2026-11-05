#include "Paddle.h"

// Constructor implementation
Paddle::Paddle(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height) {}

// Move the paddle to the left
void Paddle::move_left() {
    x_ -= 5;  // Move left by 5 units
}

// Move the paddle to the right
void Paddle::move_right() {
    x_ += 5;  // Move right by 5 units
}

// Get the current x position of the paddle
int Paddle::get_x() const {
    return x_;
}

// Get the current y position of the paddle
int Paddle::get_y() const {
    return y_;
}

// Get the width of the paddle
int Paddle::get_width() const {
    return width_;
}

// Get the height of the paddle
int Paddle::get_height() const {
    return height_;
}