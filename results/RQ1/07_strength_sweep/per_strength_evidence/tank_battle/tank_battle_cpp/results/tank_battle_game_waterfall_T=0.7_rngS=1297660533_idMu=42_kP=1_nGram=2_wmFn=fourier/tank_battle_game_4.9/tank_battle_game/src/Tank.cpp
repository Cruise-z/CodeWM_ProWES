#include "Tank.h"

Tank::Tank() : position_(0, 0) {}

void Tank::move(int x, int y) {
    position_.first = x;
    position_.second = y;
}

std::pair<int, int> Tank::get_position() const {
    return position_;
}

class Projectile* Tank::fire() {
    // In a real implementation, this would create and return a new projectile
    // For now, we'll return nullptr to indicate the basic structure
    return nullptr;
}