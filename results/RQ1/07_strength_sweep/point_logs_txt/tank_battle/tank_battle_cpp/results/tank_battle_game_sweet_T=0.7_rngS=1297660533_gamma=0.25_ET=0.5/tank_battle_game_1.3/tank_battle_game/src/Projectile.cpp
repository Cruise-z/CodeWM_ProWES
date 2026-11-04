#include "Projectile.h"

Projectile::Projectile(int x, int y) : position_{x, y} {}

void Projectile::move() {
    position_.y += kDefaultSpeed_;
}

Position Projectile::get_position() const {
    return position_;
}

bool Projectile::check_collision(int target_x, int target_y) const {
    // Simple collision detection: check if projectile is close enough to target
    const int kCollisionThreshold_ = 5;
    int dx = position_.x - target_x;
    int dy = position_.y - target_y;
    int distance_squared = dx * dx + dy * dy;
    return distance_squared <= kCollisionThreshold_ * kCollisionThreshold_;
}