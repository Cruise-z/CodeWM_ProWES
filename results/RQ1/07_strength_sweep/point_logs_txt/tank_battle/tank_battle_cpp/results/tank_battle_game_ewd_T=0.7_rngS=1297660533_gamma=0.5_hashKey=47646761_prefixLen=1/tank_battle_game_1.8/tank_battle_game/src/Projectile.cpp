#include "Projectile.h"
#include <utility>

Projectile::Projectile() : position_(0, 0) {
    // Default constructor initializes projectile at origin
}

Projectile::Projectile(int x, int y) : position_(x, y) {
    // Constructor with initial position
}

void Projectile::move() {
    // Move projectile one unit forward in its current direction (assumed to be positive x)
    position_.first += kDefaultSpeed;
}

std::pair<int, int> Projectile::get_position() const {
    return position_;
}

bool Projectile::check_collision(int target_x, int target_y) const {
    return (position_.first == target_x && position_.second == target_y);
}