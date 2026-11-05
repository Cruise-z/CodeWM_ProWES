#include "Paddle.h"

// Constructor implementation
Paddle::Paddle(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height) {}

// Move the paddle left
void Paddle::move_left() {
    // Move paddle left by 10 units (assuming fixed movement speed)
    x_ -= 10.0f;
}

// Move the paddle right
void Paddle::move_right() {
    // Move paddle right by 10 units (assuming fixed movement speed)
    x_ += 10.0f;
}

// Get the current x position
float Paddle::get_x() const {
    return x_;
}

// Get the current y position
float Paddle::get_y() const {
    return y_;
}

// Get the width of the paddle
float Paddle::get_width() const {
    return width_;
}

// Get the height of the paddle
float Paddle::get_height() const {
    return height_;
}

// Set the x position
void Paddle::set_x(float x) {
    x_ = x;
}

// Set the y position
void Paddle::set_y(float y) {
    y_ = y;
}