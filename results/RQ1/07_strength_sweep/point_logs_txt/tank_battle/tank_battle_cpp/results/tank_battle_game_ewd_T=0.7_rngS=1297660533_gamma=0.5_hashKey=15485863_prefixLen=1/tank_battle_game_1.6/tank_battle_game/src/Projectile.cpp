#include "Projectile.h"
#include "Tank.h"

// Constructor initializes projectile at given position
Projectile::Projectile(int x, int y) : position{x, y} {}

// Move projectile upward (positive y direction)
void Projectile::move() {
    position.y += SPEED;
}

// Get current position of projectile
Position Projectile::get_position() const {
    return position;
}

// Check if projectile collides with a tank
bool Projectile::check_collision(const Tank& tank) const {
    Position tank_pos = tank.get_position();
    return (position.x == tank_pos.x && position.y == tank_pos.y);
}