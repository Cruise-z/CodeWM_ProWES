#include "Tank.h"
#include "Projectile.h"
#include <cmath>

Tank::Tank(float x, float y)
    : x_(x), y_(y) {}

void Tank::move(float dx, float dy) {
    x_ += dx;
    y_ += dy;
}

std::unique_ptr<Projectile> Tank::fire() {
    // Create a projectile at the tank's current position
    return std::make_unique<Projectile>(x_, y_);
}

float Tank::get_x() const {
    return x_;
}

float Tank::get_y() const {
    return y_;
}