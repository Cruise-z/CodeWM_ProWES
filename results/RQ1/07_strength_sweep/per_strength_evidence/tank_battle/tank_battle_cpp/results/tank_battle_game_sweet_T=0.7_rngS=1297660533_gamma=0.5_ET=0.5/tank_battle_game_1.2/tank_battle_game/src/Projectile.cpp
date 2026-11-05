#include "Projectile.h"

Projectile::Projectile() : position{DEFAULT_X, DEFAULT_Y} {}

Projectile::Projectile(int x, int y) : position{x, y} {}

void Projectile::move(int dx, int dy) {
    position.x += dx;
    position.y += dy;
}

bool Projectile::check_collision(int x, int y) const {
    return (position.x == x && position.y == y);
}

Position Projectile::get_position() const {
    return position;
}