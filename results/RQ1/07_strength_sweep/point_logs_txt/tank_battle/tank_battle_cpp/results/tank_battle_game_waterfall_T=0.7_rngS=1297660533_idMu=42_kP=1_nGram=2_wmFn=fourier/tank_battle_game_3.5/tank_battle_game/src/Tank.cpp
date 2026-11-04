#include "Tank.h"

// Constructor with default position at (0, 0)
Tank::Tank(int x, int y) : x_(x), y_(y) {}

// Move the tank to a new position
void Tank::move(int new_x, int new_y) {
    x_ = new_x;
    y_ = new_y;
}

// Fire a projectile from the tank's current position
std::unique_ptr<Projectile> Tank::fire() {
    return std::make_unique<Projectile>(x_, y_);
}

// Get the current position of the tank
int Tank::get_x() const {
    return x_;
}

// Get the current position of the tank
int Tank::get_y() const {
    return y_;
}