#include "Projectile.h"

Projectile::Projectile(int x, int y) : position{x, y} {}

void Projectile::move() {
    position.y += MOVE_DELTA;
}

Position Projectile::get_position() const {
    return position;
}

bool Projectile::check_collision(int x, int y) const {
    return (position.x == x && position.y == y);
}