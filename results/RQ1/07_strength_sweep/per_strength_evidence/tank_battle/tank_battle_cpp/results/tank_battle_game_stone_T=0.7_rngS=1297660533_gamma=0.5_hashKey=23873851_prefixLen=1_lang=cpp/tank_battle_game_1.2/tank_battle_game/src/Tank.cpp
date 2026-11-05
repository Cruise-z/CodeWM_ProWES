#include "Tank.h"
#include "Projectile.h"
#include <cmath>

// Constructor implementation
Tank::Tank(float x, float y) 
    : x_(x), 
      y_(y) {
}

// Destructor implementation
Tank::~Tank() = default;

// Move the tank to a new position
void Tank::move(float x, float y) {
    x_ = x;
    y_ = y;
}

// Fire a projectile from the tank's current position
std::unique_ptr<Projectile> Tank::fire(float target_x, float target_y) {
    return std::make_unique<Projectile>(x_, y_, target_x, target_y);
}

// Get the current X coordinate of the tank
float Tank::get_x() const {
    return x_;
}

// Get the current Y coordinate of the tank
float Tank::get_y() const {
    return y_;
}