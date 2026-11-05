#include "Projectile.h"

Projectile::Projectile(int x, int y) : x_(x), y_(y) {}

void Projectile::move(int new_x, int new_y) {
    x_ = new_x;
    y_ = new_y;
}

std::pair<int, int> Projectile::get_position() const {
    return std::make_pair(x_, y_);
}

bool Projectile::check_collision(int target_x, int target_y) const {
    return (x_ == target_x && y_ == target_y);
}