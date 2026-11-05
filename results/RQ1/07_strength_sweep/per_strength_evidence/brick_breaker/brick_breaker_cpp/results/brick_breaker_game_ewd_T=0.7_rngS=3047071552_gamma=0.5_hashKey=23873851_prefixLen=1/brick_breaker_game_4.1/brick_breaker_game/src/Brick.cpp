#include "Brick.h"

// Constructor with default values
explicit Brick::Brick(int x, int y, int width, int height)
    : x_(x),
      y_(y),
      width_(width),
      height_(height),
      destroyed_(false) {
}

// Destroy the brick
void Brick::destroy() {
    destroyed_ = true;
}

// Check if the brick is destroyed
bool Brick::is_destroyed() const {
    return destroyed_;
}

// Getters for brick position
int Brick::get_x() const {
    return x_;
}

int Brick::get_y() const {
    return y_;
}

// Getters for brick dimensions
int Brick::get_width() const {
    return width_;
}

int Brick::get_height() const {
    return height_;
}