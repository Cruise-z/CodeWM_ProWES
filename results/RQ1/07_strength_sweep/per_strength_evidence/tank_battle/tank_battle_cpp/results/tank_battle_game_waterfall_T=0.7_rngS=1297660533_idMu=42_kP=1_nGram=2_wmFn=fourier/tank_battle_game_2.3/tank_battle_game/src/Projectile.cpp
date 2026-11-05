#include "Projectile.h"

// Constructor with default position, direction and speed
Projectile::Projectile(int x, int y, int direction, int speed) 
    : x_(x), y_(y), direction_(direction), speed_(speed) {}

// Move the projectile forward
void Projectile::move() {
    // For simplicity, we'll just move the projectile forward in its current direction
    // In a real implementation, this might involve trigonometric calculations
    // to move in the direction specified by direction_
    x_ += speed_;  // Move speed units to the right
    y_ += speed_;  // Move speed units up
}

// Check if the projectile collides with a target at given coordinates
bool Projectile::check_collision(int target_x, int target_y) {
    // Simple collision detection: check if projectile is at the same position as target
    return (x_ == target_x && y_ == target_y);
}

// Get projectile position
int Projectile::get_x() const {
    return x_;
}

int Projectile::get_y() const {
    return y_;
}

// Get projectile direction
int Projectile::get_direction() const {
    return direction_;
}

// Get projectile speed
int Projectile::get_speed() const {
    return speed_;
}