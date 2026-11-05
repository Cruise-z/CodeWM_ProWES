#include "Tank.h"

// Constructor with default position at origin
explicit Tank::Tank(int x, int y) : x_(x), y_(y), direction_(0) {}

// Move the tank one step in its current direction
void Tank::move() {
    switch (direction_) {
        case 0:  // Right
            x_ += 1;
            break;
        case 90: // Up
            y_ += 1;
            break;
        case 180: // Left
            x_ -= 1;
            break;
        case 270: // Down
            y_ -= 1;
            break;
        default:
            // Invalid direction, do nothing
            break;
    }
}

// Fire a projectile in the current direction
std::unique_ptr<Projectile> Tank::fire() {
    // Create a projectile at the tank's current position, moving in the tank's direction
    return std::make_unique<Projectile>(x_, y_, direction_);
}

// Getters
int Tank::get_x() const {
    return x_;
}

int Tank::get_y() const {
    return y_;
}

int Tank::get_direction() const {
    return direction_;
}

// Setters
void Tank::set_position(int x, int y) {
    x_ = x;
    y_ = y;
}

void Tank::set_direction(int direction) {
    // Normalize direction to be within [0, 360)
    direction_ = ((direction % 360) + 360) % 360;
}