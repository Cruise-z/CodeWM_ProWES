#include "Tank.h"
#include "Projectile.h"

Tank::Tank(int x, int y)
    : x_(x),
      y_(y) {}

void Tank::move() {
    // Move the tank one unit forward (simplified implementation)
    x_ += 1;
    y_ += 1;
}

Projectile* Tank::fire() {
    // Create and return a new projectile at the tank's current position
    return new Projectile(x_, y_);
}

int Tank::get_x() const {
    return x_;
}

int Tank::get_y() const {
    return y_;
}