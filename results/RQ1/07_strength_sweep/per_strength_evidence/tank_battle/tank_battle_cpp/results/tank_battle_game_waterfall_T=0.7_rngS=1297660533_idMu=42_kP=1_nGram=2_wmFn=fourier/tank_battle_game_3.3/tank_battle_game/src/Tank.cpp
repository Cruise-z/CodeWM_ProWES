#include "Tank.h"

Tank::Tank() : position_({0.0f, 0.0f}) {}

void Tank::move(float x, float y) {
    position_.x = x;
    position_.y = y;
}

Position Tank::get_position() const {
    return position_;
}

std::unique_ptr<Projectile> Tank::fire() {
    return std::make_unique<Projectile>(position_.x, position_.y);
}