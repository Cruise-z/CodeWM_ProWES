#include "Brick.h"

// Constructor implementation with default values
Brick::Brick(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(false) {}

// Getter implementations
int Brick::x() const {
    return x_;
}

int Brick::y() const {
    return y_;
}

int Brick::width() const {
    return width_;
}

int Brick::height() const {
    return height_;
}

bool Brick::destroyed() const {
    return destroyed_;
}

// Setter implementations
void Brick::set_x(int x) {
    x_ = x;
}

void Brick::set_y(int y) {
    y_ = y;
}

void Brick::set_width(int width) {
    width_ = width;
}

void Brick::set_height(int height) {
    height_ = height;
}

// Mark the brick as destroyed
void Brick::destroy() {
    destroyed_ = true;
}

// Check if a point is inside the brick
bool Brick::contains(int x, int y) const {
    return (x >= x_ && x <= x_ + width_ && y >= y_ && y <= y_ + height_);
}