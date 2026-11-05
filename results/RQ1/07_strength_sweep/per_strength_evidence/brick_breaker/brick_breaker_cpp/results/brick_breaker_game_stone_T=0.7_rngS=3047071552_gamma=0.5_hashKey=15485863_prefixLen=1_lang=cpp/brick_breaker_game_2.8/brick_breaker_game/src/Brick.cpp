#include "Brick.h"

// Constructor implementation with default values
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
void Brick::set_x(float x) {
    x_ = x;
}

void Brick::set_y(float y) {
    y_ = y;
}

void Brick::set_width(float width) {
    width_ = width;
}

void Brick::set_height(float height) {
    height_ = height;
}

// Reset brick position and state
void Brick::reset(float x, float y) {
    x_ = x;
    y_ = y;
    destroyed_ = false;
}