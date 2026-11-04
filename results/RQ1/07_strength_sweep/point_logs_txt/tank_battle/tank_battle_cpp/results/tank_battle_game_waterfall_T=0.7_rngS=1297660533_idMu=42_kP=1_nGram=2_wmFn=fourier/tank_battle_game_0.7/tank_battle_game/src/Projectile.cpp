#include "Projectile.h"

// Constructor implementation
Projectile::Projectile(int x, int y) : position_{x, y} {}

// Destructor implementation
Projectile::~Projectile() = default;

// Move the projectile one unit upward
void Projectile::move() {
    position_.y += 1;
}

// Get the current position of the projectile
Position Projectile::get_position() const {
    return position_;
}

// Check if the projectile collides with a target at given coordinates
bool Projectile::check_collision(int target_x, int target_y) const {
    return (position_.x == target_x && position_.y == target_y);
}