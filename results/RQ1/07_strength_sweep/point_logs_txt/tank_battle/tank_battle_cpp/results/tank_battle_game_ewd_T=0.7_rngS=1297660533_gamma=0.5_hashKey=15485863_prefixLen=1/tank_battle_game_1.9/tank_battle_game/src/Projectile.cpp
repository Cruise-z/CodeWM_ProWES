#include "Projectile.h"
#include "Tank.h"

// Default constructor - initializes projectile at position (0, 0)
Projectile::Projectile() : x_(0), y_(0) {}

// Constructor with initial position
Projectile::Projectile(int x, int y) : x_(x), y_(y) {}

// Move projectile upward
void Projectile::move() {
    y_ += SPEED;
}

// Check if projectile collides with a tank
bool Projectile::check_collision(const Tank& tank) const {
    return (x_ == tank.get_x() && y_ == tank.get_y());
}

// Get current x position
int Projectile::get_x() const {
    return x_;
}

// Get current y position
int Projectile::get_y() const {
    return y_;
}