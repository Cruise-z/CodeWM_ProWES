#include "Tank.h"
#include "Projectile.h"
#include <memory>

Tank::Tank() : position_({0.0f, 0.0f}) {}

Tank::~Tank() = default;

Position Tank::get_position() const {
    return position_;
}

void Tank::move(float dx, float dy) {
    position_.x += dx;
    position_.y += dy;
}

std::unique_ptr<Projectile> Tank::fire() {
    // Create a projectile at the tank's current position, moving right
    return std::make_unique<Projectile>(position_.x, position_.y, 1.0f, 0.0f);
}