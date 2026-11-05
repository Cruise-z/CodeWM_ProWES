#include "Projectile.h"

Projectile::Projectile(int x, int y) : position_(x, y) {}

void Projectile::move() {
    position_.first += 1;  // Move one unit forward in the x direction
}

std::pair<int, int> Projectile::get_position() const {
    return position_;
}

bool Projectile::check_collision(int target_x, int target_y) const {
    return (position_.first == target_x && position_.second == target_y);
}