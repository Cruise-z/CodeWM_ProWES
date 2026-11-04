#include "Projectile.h"

Projectile::Projectile() : position_({0, 0}) {}

std::pair<int, int> Projectile::get_position() const {
    return position_;
}

void Projectile::set_position(std::pair<int, int> position) {
    position_ = position;
}

void Projectile::move() {
    position_.second += 1;
}

bool Projectile::check_collision(const Tank& tank) const {
    auto tank_pos = tank.get_position();
    return (position_.first == tank_pos.first && position_.second == tank_pos.second);
}