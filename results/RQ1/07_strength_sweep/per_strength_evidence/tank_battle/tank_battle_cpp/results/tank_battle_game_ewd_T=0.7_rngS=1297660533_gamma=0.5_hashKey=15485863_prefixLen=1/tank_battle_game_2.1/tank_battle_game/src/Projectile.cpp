#include "Projectile.h"
#include "Tank.h"

// Constructor with initial position and direction
Projectile::Projectile(int x, int y, int dx, int dy) 
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

// Move the projectile according to its direction
void Projectile::move() {
    x_ += dx_;
    y_ += dy_;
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