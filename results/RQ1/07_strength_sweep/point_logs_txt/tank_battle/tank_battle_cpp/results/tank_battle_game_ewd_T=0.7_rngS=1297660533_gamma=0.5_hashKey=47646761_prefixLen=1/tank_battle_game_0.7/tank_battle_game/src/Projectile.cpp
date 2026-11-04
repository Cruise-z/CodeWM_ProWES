#include "Projectile.h"
#include "Tank.h"
#include <cmath>

// Constructor with initial position
Projectile::Projectile(int x, int y) : x_position(x), y_position(y) {}

// Move the projectile forward
void Projectile::move() {
    // For simplicity, we'll move the projectile diagonally
    // In a real implementation, this might depend on direction
    x_position += SPEED;
    y_position += SPEED;
}

// Check if this projectile collides with a given tank
bool Projectile::check_collision(const Tank& tank) const {
    int tank_x = tank.get_x();
    int tank_y = tank.get_y();
    
    // Calculate Euclidean distance between projectile and tank
    double dx = x_position - tank_x;
    double dy = y_position - tank_y;
    double distance = std::sqrt(dx * dx + dy * dy);
    
    // Collision occurs if distance is less than or equal to collision radius
    return distance <= COLLISION_RADIUS;
}

// Get the current x position of the projectile
int Projectile::get_x() const {
    return x_position;
}

// Get the current y position of the projectile
int Projectile::get_y() const {
    return y_position;
}