#include "Tank.h"
#include "Projectile.h"
#include <cmath>

// Constructor implementation
Tank::Tank(float x, float y) : x_(x), y_(y), direction_(0.0f) {}

// Destructor implementation
Tank::~Tank() = default;

// Move the tank in its current direction
void Tank::move() {
    x_ += kSpeed_ * cosf(direction_);
    y_ += kSpeed_ * sinf(direction_);
}

// Fire a projectile from the tank
Projectile* Tank::fire() {
    // Create a projectile at the tank's position with velocity in the tank's direction
    return new Projectile(x_, y_, kSpeed_ * cosf(direction_), kSpeed_ * sinf(direction_));
}

// Get the current x-coordinate of the tank
float Tank::get_x() const {
    return x_;
}

// Get the current y-coordinate of the tank
float Tank::get_y() const {
    return y_;
}

// Get the current direction of the tank
float Tank::get_direction() const {
    return direction_;
}

// Set the direction of the tank
void Tank::set_direction(float direction) {
    direction_ = direction;
}