#include "Tank.h"
#include "Projectile.h"
#include <memory>

Tank::Tank(float x, float y) : x_(x), y_(y) {}

void Tank::move(float x, float y) {
    x_ = x;
    y_ = y;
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