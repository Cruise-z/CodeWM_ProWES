#include "Tank.h"
#include "Projectile.h"

Tank::Tank() : position{DEFAULT_X, DEFAULT_Y} {}

void Tank::move(int x, int y) {
    position.x = x;
    position.y = y;
}

Position Tank::get_position() const {
    return position;
}

std::unique_ptr<Projectile> Tank::fire() {
    return std::make_unique<Projectile>(position.x, position.y);
}