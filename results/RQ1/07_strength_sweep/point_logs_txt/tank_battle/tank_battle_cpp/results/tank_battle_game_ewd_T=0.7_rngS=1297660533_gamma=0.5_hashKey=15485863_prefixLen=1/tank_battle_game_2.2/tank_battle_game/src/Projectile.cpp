#include "Projectile.h"
#include "Tank.h"

// Default constructor initializes projectile at position (0, 0) with no movement
Projectile::Projectile() : x_(0), y_(0), dx_(0), dy_(0) {}

// Constructor with explicit position and movement direction
Projectile::Projectile(int x, int y, int dx, int dy) 
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

// Move the projectile by its delta values
void Projectile::move() {
    x_ += dx_;
    y_ += dy_;
}

// Check if the projectile collides with a tank at the current position
bool Projectile::check_collision(const Tank& tank) const {
    return (x_ == tank.get_x() && y_ == tank.get_y());
}

// Get the current x position of the projectile
int Projectile::get_x() const {
    return x_;
}

// Get the current y position of the projectile
int Projectile::get_y() const {
    return y_;
}