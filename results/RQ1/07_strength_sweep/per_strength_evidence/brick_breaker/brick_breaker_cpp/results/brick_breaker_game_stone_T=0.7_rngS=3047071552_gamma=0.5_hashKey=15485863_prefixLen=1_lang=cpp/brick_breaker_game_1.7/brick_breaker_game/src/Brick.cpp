#include "Brick.h"
#include <algorithm>

// Constructor with default values
Brick::Brick(double x, double y, double width, double height, bool destroyed)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(destroyed) {}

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

bool Brick::is_destroyed() const {
    return destroyed_;
}

// Setters
void Brick::set_x(double x) {
    x_ = x;
}

void Brick::set_y(double y) {
    y_ = y;
}

void Brick::set_width(double width) {
    width_ = width;
}

void Brick::set_height(double height) {
    height_ = height;
}

void Brick::set_destroyed(bool destroyed) {
    destroyed_ = destroyed;
}

// Destroy the brick
void Brick::destroy() {
    destroyed_ = true;
}

// Reset the brick to its initial state
void Brick::reset() {
    destroyed_ = false;
}