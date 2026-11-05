#include "Projectile.h"
#include "Tank.h"
#include <utility>

Projectile::Projectile(int x, int y) : position_(x, y) {}

void Projectile::move() {
    // Move projectile upward (increase y coordinate)
    position_.second += 1;
}

std::pair<int, int> Projectile::get_position() const {
    return position_;
}

bool Projectile::check_collision(const Tank& tank) const {
    auto tank_pos = tank.get_position();
    return (position_.first == tank_pos.first && position_.second == tank_pos.second);
}