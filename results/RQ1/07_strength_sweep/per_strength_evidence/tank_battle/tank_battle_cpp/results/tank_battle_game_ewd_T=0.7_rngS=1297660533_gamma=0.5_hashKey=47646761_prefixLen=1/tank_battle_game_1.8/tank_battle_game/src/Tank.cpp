#include "Tank.h"
#include "Projectile.h"
#include <utility>

Tank::Tank() : position_(0, 0) {
    // Constructor implementation
}

void Tank::move(int x, int y) {
    position_.first = x;
    position_.second = y;
}

std::pair<int, int> Tank::get_position() const {
    return position_;
}

Projectile Tank::fire() const {
    return Projectile(position_.first, position_.second);
}