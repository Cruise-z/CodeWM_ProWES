#include "Projectile.h"

// Constructor with default position at (0, 0)
Projectile::Projectile(int x, int y) : x_(x), y_(y) {}

// Move the projectile to a new position
void Projectile::move(int new_x, int new_y) {
    x_ = new_x;
    y_ = new_y;
}

// Check if this projectile collides with another projectile
bool Projectile::check_collision(const Projectile& other) const {
    return (x_ == other.x_) && (y_ == other.y_);
}

// Get the current position of the projectile
int Projectile::get_x() const {
    return x_;
}

// Get the current position of the projectile
int Projectile::get_y() const {
    return y_;
}