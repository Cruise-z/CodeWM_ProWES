#include "Tank.h"

Tank::Tank() : position{DEFAULT_X, DEFAULT_Y} {}

void Tank::move(int dx, int dy) {
    position.x += dx;
    position.y += dy;
}

std::unique_ptr<Projectile> Tank::fire() {
    return std::make_unique<Projectile>(position.x, position.y);
}

Position Tank::get_position() const {
    return position;
}