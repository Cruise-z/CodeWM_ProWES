#include "Brick.h"

// Constructor implementation
Brick::Brick(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(false) {}

// Destroy the brick
void Brick::destroy() {
    destroyed_ = true;
}

// Check if the brick is destroyed
bool Brick::is_destroyed() const {
    return destroyed_;
}

// Get the current x position of the brick
int Brick::get_x() const {
    return x_;
}

// Get the current y position of the brick
int Brick::get_y() const {
    return y_;
}

// Get the width of the brick
int Brick::get_width() const {
    return width_;
}

// Get the height of the brick
int Brick::get_height() const {
    return height_;
}