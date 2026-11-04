#include "Brick.h"

// Constructor with default values
Brick::Brick(double x, double y, double width, double height) 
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
double Brick::get_x() const {
    return x_;
}

double Brick::get_y() const {
    return y_;
}

double Brick::get_width() const {
    return width_;
}

double Brick::get_height() const {
    return height_;
}

// Setters
void Brick::set_position(double x, double y) {
    x_ = x;
    y_ = y;
}

void Brick::set_size(double width, double height) {
    width_ = width;
    height_ = height;
}

// Reset brick to initial state
void Brick::reset() {
    x_ = 0.0;
    y_ = 0.0;
    width_ = 20.0;
    height_ = 10.0;
    destroyed_ = false;
}