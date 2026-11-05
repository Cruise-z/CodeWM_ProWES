#include "Projectile.h"

Projectile::Projectile(float x, float y) : position_({x, y}) {}

void Projectile::move(float x, float y) {
    position_.x = x;
    position_.y = y;
}

Position Projectile::get_position() const {
    return position_;
}

bool Projectile::check_collision(const Tank& tank) const {
    auto tank_pos = tank.get_position();
    return (position_.x == tank_pos.x && position_.y == tank_pos.y);
}