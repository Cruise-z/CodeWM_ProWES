#include "Projectile.h"

// Constructor
Projectile::Projectile(int x, int y, int direction) 
    : x_(x), y_(y), direction_(direction) {}

// Move the projectile one step in its current direction
void Projectile::move() {
    switch (direction_) {
        case 0:  // Right
            x_ += SPEED;
            break;
        case 90: // Up
            y_ += SPEED;
            break;
        case 180: // Left
            x_ -= SPEED;
            break;
        case 270: // Down
            y_ -= SPEED;
            break;
        default:
            // Invalid direction, do nothing
            break;
    }
}

// Check if the projectile collides with a target at given coordinates
bool Projectile::check_collision(int target_x, int target_y) const {
    // Simple collision detection: if projectile is at the same position as target
    return (x_ == target_x && y_ == target_y);
}

// Getters
int Projectile::get_x() const {
    return x_;
}

int Projectile::get_y() const {
    return y_;
}

int Projectile::get_direction() const {
    return direction_;
}