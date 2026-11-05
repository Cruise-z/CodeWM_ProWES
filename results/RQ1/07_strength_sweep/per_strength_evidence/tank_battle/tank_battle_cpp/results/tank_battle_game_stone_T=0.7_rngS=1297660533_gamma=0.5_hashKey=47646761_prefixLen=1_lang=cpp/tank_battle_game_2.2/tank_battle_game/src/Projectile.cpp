#include "Projectile.h"
#include <utility>

Projectile::Projectile(float x, float y, float dx, float dy)
    : position_(x, y), velocity_(dx, dy) {}

void Projectile::move() {
    position_.first += velocity_.first;
    position_.second += velocity_.second;
}

std::pair<float, float> Projectile::get_position() const {
    return position_;
}

bool Projectile::check_collision(float x, float y) const {
    return (position_.first == x && position_.second == y);
}