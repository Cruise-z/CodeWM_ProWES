#include "Projectile.h"

Projectile::Projectile(float x, float y) : position_{x, y} {}

Projectile::~Projectile() = default;

void Projectile::move() {
    position_.y += kMovementSpeed_;
}

Position Projectile::get_position() const {
    return position_;
}

bool Projectile::check_collision(float x, float y) const {
    return (position_.x == x && position_.y == y);
}