#include "Tank.h"

Tank::Tank() : x_(0.0f), y_(0.0f) {}

Tank::Tank(float x, float y) : x_(x), y_(y) {}

void Tank::move(float dx, float dy) {
    x_ += dx;
    y_ += dy;
}

Projectile Tank::fire() {
    // Create a projectile at the tank's current position with a fixed velocity
    return Projectile(x_, y_, 1.0f, 0.0f);
}

float Tank::get_x() const {
    return x_;
}

float Tank::get_y() const {
    return y_;
}