#include "Tank.h"
#include "Projectile.h"
#include <memory>

// Constructor with default position at (0, 0)
Tank::Tank(int x, int y) : x_position(x), y_position(y) {}

// Move the tank to a new position
void Tank::move(int new_x, int new_y) {
    x_position = new_x;
    y_position = new_y;
}

// Fire a projectile from the tank's current position
std::unique_ptr<Projectile> Tank::fire() {
    return std::make_unique<Projectile>(x_position, y_position);
}

// Get the current x position of the tank
int Tank::get_x() const {
    return x_position;
}

// Get the current y position of the tank
int Tank::get_y() const {
    return y_position;
}