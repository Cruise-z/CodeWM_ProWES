#include "Tank.h"
#include "Projectile.h"

Tank::Tank() : position_{0, 0} {}

Tank::~Tank() = default;

Point Tank::get_position() const {
    return position_;
}

void Tank::move(int x, int y) {
    position_.x = x;
    position_.y = y;
}

Projectile* Tank::fire() {
    return new Projectile(position_.x, position_.y, position_.x + 10, position_.y + 10);
}