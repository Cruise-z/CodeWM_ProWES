#include "Projectile.h"
#include "Tank.h"
#include <cmath>

Projectile::Projectile(int start_x, int start_y, int target_x, int target_y)
    : start_x_(start_x),
      start_y_(start_y),
      target_x_(target_y),
      target_y_(target_y),
      current_x_(start_x),
      current_y_(start_y) {}

void Projectile::move() {
    // Calculate the distance to the target
    int dx = target_x_ - current_x_;
    int dy = target_y_ - current_y_;
    
    // Calculate the distance squared (to avoid sqrt)
    int dist_sq = dx * dx + dy * dy;
    
    // If we haven't reached the target yet
    if (dist_sq > 0) {
        // Normalize the direction vector
        float magnitude = std::sqrt(dist_sq);
        
        // Move towards the target by SPEED units
        current_x_ += static_cast<int>(dx * SPEED / magnitude);
        current_y_ += static_cast<int>(dy * SPEED / magnitude);
    }
}

bool Projectile::is_at_target() const {
    return (current_x_ == target_x_ && current_y_ == target_y_);
}

bool Projectile::check_collision(const Tank& tank) const {
    // Get the tank's position
    int tank_x = tank.get_x();
    int tank_y = tank.get_y();
    
    // Check if the projectile is at the same position as the tank
    return (current_x_ == tank_x && current_y_ == tank_y);
}

std::pair<int, int> Projectile::get_position() const {
    return std::make_pair(current_x_, current_y_);
}

std::pair<int, int> Projectile::get_target() const {
    return std::make_pair(target_x_, target_y_);
}