#include "Projectile.h"

// Constructor implementation
Projectile::Projectile(int initial_position) : position_(initial_position) {}

// Destructor implementation
Projectile::~Projectile() = default;

// Move the projectile by incrementing its position
void Projectile::move() {
    position_++;
}

// Check if the projectile collides with a given position
bool Projectile::check_collision(int position) const {
    return position_ == position;
}

// Get the current position of the projectile
int Projectile::get_position() const {
    return position_;
}