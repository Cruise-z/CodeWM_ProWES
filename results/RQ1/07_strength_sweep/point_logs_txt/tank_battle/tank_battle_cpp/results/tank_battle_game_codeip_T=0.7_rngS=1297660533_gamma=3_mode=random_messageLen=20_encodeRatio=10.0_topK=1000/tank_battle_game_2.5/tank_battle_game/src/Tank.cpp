#include "Tank.h"
#include "Projectile.h"

Tank::Tank() : x_(0.0f), y_(0.0f) {}

Tank::Tank(float x, float y) : x_(x), y_(y) {}

Tank::~Tank() = default;

void Tank::move(float x, float y) {
    x_ = x;
    y_ = y;
}

float Tank::get_x() const {
    return x_;
}

float Tank::get_y() const {
    return y_;
}

Projectile* Tank::fire() {
    // Create a new projectile at the tank's current position
    // with a velocity moving right (dx = 1.0f, dy = 0.0f)
    return new Projectile(x_, y_, 1.0f, 0.0f);
}