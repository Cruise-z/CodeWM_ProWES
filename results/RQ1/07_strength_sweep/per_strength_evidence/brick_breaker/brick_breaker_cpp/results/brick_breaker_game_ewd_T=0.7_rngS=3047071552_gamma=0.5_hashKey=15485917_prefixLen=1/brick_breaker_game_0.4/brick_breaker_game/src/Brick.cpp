#include "Brick.h"

// Constructor implementation
Brick::Brick(double x, double y, double width, double height)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(false) {}

// Destroy the brick by marking it as destroyed
void Brick::destroy() {
    destroyed_ = true;
}

// Check if the brick has been destroyed
bool Brick::is_destroyed() const {
    return destroyed_;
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
void Brick::set_x(double x) {
    x_ = x;
}

void Brick::set_y(double y) {
    y_ = y;
}