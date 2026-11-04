#include "Projectile.h"
#include "Tank.h"
#include <utility>

// Constructor with default position at (0, 0)
Projectile::Projectile(int x, int y) : x_(x), y_(y) {}

// Move constructor
Projectile::Projectile(Projectile&& other) noexcept 
    : x_(other.x_), y_(other.y_) {
    other.x_ = 0;
    other.y_ = 0;
}

// Move assignment operator
Projectile& Projectile::operator=(Projectile&& other) noexcept {
    if (this != &other) {
        x_ = other.x_;
        y_ = other.y_;
        other.x_ = 0;
        other.y_ = 0;
    }
    return *this;
}

// Move the projectile to a new position
void Projectile::move() {
    // Simple movement logic - move one unit in x and y directions
    ++x_;
    ++y_;
}

// Check if the projectile collides with a tank
bool Projectile::check_collision(const Tank& tank) const {
    // Get the position of the tank
    int tank_x = tank.get_x();
    int tank_y = tank.get_y();
    
    // Check if projectile and tank are at the same position
    return (x_ == tank_x && y_ == tank_y);
}

// Get the current position of the projectile
std::pair<int, int> Projectile::get_position() const {
    return std::make_pair(x_, y_);
}