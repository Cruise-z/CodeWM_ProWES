#include "Tank.h"

// Default constructor initializes tank at position (0, 0)
Tank::Tank() : x_(0), y_(0) {}

// Constructor with initial position
Tank::Tank(int x, int y) : x_(x), y_(y) {}

// Move the tank by dx and dy
void Tank::move(int dx, int dy) {
    x_ += dx;
    y_ += dy;
}

// Get current x position
int Tank::get_x() const {
    return x_;
}

// Get current y position
int Tank::get_y() const {
    return y_;
}