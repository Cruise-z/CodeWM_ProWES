#include "Tank.h"
#include "Projectile.h"

Tank::Tank() : position_{0, 0} {}

void Tank::move(int dx, int dy) {
    position_.x += dx;
    position_.y += dy;
}

Position Tank::get_position() const {
    return position_;
}

std::unique_ptr<Projectile> Tank::fire() {
    return std::make_unique<Projectile>(position_.x, position_.y);
}