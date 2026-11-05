#include "Projectile.h"

// Constructor initializes the projectile at the specified initial position
Projectile::Projectile(int initial_position) : position_(initial_position) {}

// Move the projectile one unit forward
void Projectile::move() {
    position_++;
}

// Check if the projectile collides with a target at the specified position
bool Projectile::check_collision(int target_position) const {
    return position_ == target_position;
}

// Get the current position of the projectile
int Projectile::get_position() const {
    return position_;
}