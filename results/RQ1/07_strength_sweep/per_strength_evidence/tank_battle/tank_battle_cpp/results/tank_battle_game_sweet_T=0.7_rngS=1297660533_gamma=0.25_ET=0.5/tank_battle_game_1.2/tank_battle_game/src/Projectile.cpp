#include "Projectile.h"

Projectile::Projectile(int x, int y) : position_{x, y} {}

void Projectile::move() {
    position_.y += 1;  // Assuming upward movement
}

bool Projectile::check_collision(int target_x, int target_y) const {
    return (position_.x == target_x && position_.y == target_y);
}

Position Projectile::get_position() const {
    return position_;
}