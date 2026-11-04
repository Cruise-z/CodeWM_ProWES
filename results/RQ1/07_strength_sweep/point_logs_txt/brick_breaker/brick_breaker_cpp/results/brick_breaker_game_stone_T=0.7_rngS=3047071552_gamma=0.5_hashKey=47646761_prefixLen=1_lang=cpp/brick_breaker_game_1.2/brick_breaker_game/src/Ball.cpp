#include "Ball.h"

// Constructor implementation
Ball::Ball(float x, float y, float dx, float dy, float width, float height)
    : x_(x), y_(y), dx_(dx), dy_(dy), width_(width), height_(height) {}

// Move the ball according to its velocity
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

// Get the current x position
float Ball::get_x() const {
    return x_;
}

// Get the current y position
float Ball::get_y() const {
    return y_;
}

// Get the horizontal velocity
float Ball::get_dx() const {
    return dx_;
}

// Get the vertical velocity
float Ball::get_dy() const {
    return dy_;
}

// Get the width of the ball
float Ball::get_width() const {
    return width_;
}

// Get the height of the ball
float Ball::get_height() const {
    return height_;
}

// Set the x position
void Ball::set_x(float x) {
    x_ = x;
}

// Set the y position
void Ball::set_y(float y) {
    y_ = y;
}

// Set the horizontal velocity
void Ball::set_dx(float dx) {
    dx_ = dx;
}

// Set the vertical velocity
void Ball::set_dy(float dy) {
    dy_ = dy;
}