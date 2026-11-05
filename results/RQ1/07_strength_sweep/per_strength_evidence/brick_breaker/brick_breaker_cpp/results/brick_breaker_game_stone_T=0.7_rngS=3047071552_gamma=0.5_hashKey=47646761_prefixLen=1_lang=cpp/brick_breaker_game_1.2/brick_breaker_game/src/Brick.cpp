#include "Brick.h"

// Constructor implementation
Brick::Brick(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(false) {}

// Destroy the brick
void Brick::destroy() {
    destroyed_ = true;
}

// Check if the brick is destroyed
bool Brick::is_destroyed() const {
    return destroyed_;
}

// Get the current x position
float Brick::get_x() const {
    return x_;
}

// Get the current y position
float Brick::get_y() const {
    return y_;
}

// Get the width of the brick
float Brick::get_width() const {
    return width_;
}

// Get the height of the brick
float Brick::get_height() const {
    return height_;
}

// Set the x position
void Brick::set_x(float x) {
    x_ = x;
}

// Set the y position
void Brick::set_y(float y) {
    y_ = y;
}