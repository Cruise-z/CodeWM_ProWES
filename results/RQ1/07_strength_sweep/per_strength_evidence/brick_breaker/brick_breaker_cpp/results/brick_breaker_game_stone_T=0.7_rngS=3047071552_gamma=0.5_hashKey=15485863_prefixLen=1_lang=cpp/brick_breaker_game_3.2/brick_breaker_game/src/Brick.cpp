#include "Brick.h"

// Constructor implementation with default values
Brick::Brick(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(false) {}

// Check if the brick is destroyed
bool Brick::is_destroyed() const {
    return destroyed_;
}

// Destroy the brick
void Brick::destroy() {
    destroyed_ = true;
}

// Getters
float Brick::get_x() const {
    return x_;
}

float Brick::get_y() const {
    return y_;
}

float Brick::get_width() const {
    return width_;
}

float Brick::get_height() const {
    return height_;
}

// Setters
void Brick::set_position(float x, float y) {
    x_ = x;
    y_ = y;
}

// Reset brick to initial state
void Brick::reset() {
    x_ = 0.0f;
    y_ = 0.0f;
    destroyed_ = false;
}