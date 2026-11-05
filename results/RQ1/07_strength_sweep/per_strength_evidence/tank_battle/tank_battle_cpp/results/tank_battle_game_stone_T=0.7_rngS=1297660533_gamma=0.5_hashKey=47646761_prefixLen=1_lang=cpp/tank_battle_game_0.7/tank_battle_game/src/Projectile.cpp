#include "Projectile.h"
#include "Tank.h"
#include <cmath>

// Constructor with initial position
Projectile::Projectile(int x, int y) : x_position(x), y_position(y) {}

// Move constructor
Projectile::Projectile(Projectile&& other) noexcept 
    : x_position(other.x_position), 
      y_position(other.y_position) {
    other.x_position = 0;
    other.y_position = 0;
}

// Move assignment operator
Projectile& Projectile::operator=(Projectile&& other) noexcept {
    if (this != &other) {
        x_position = other.x_position;
        y_position = other.y_position;
        other.x_position = 0;
        other.y_position = 0;
    }
    return *this;
}

// Getters for position
int Projectile::get_x() const {
    return x_position;
}

int Projectile::get_y() const {
    return y_position;
}

// Move projectile forward
void Projectile::move() {
    x_position += SPEED;
    y_position += SPEED;
}

// Check collision with a tank
bool Projectile::check_collision(const Tank& tank) const {
    int tank_x = tank.get_x();
    int tank_y = tank.get_y();
    
    // Calculate Euclidean distance between projectile and tank
    double dx = static_cast<double>(x_position - tank_x);
    double dy = static_cast<double>(y_position - tank_y);
    double distance = std::sqrt(dx * dx + dy * dy);
    
    // Return true if distance is less than or equal to collision radius
    return distance <= COLLISION_RADIUS;
}