#include "Tank.h"
#include "Projectile.h"
#include <utility>

Tank::Tank() : position_(0.0f, 0.0f) {}

void Tank::move(float x, float y) {
    position_.first = x;
    position_.second = y;
}

std::pair<float, float> Tank::get_position() const {
    return position_;
}

Projectile* Tank::fire() {
    // Create a projectile at the tank's current position, moving right
    return new Projectile(position_.first, position_.second, 1.0f, 0.0f);
}