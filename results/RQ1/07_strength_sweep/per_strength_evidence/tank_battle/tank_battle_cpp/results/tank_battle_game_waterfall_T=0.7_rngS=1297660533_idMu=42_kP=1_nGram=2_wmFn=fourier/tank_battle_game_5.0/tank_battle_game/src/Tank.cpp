#include "Tank.h"
#include "Projectile.h"
#include <memory>

Tank::Tank() : position_(0, 0) {}

void Tank::move(int x, int y) {
    position_.first = x;
    position_.second = y;
}

std::pair<int, int> Tank::get_position() const {
    return position_;
}

std::shared_ptr<Projectile> Tank::fire() {
    return std::make_shared<Projectile>(position_.first, position_.second);
}