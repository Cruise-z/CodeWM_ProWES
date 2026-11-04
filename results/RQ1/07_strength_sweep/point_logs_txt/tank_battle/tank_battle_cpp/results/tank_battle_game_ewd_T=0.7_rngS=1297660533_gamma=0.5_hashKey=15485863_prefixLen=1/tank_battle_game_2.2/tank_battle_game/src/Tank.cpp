#include "Tank.h"

// Default constructor initializes tank at position (0, 0)
Tank::Tank() : x_(0), y_(0) {}

// Constructor with explicit position
Tank::Tank(int x, int y) : x_(x), y_(y) {}

// Move the tank by dx and dy units
void Tank::move(int dx, int dy) {
    x_ += dx;
    y_ += dy;
}

// Get the current x position of the tank
int Tank::get_x() const {
    return x_;
}

// Get the current y position of the tank
int Tank::get_y() const {
    return y_;
}