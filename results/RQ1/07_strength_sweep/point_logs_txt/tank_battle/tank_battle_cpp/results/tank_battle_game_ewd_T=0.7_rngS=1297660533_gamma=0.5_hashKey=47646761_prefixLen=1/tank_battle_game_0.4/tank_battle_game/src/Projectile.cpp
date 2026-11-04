#include "Projectile.h"
#include "Tank.h"
#include <cmath>

Projectile::Projectile(int x, int y) : x_(x), y_(y) {}

void Projectile::move() {
    // Move projectile forward (assuming it moves right)
    x_ += kSpeed;
}

bool Projectile::check_collision(const Tank& tank) const {
    // Calculate distance between projectile and tank
    int tank_x = tank.get_x();
    int tank_y = tank.get_y();
    
    // Euclidean distance
    double dx = x_ - tank_x;
    double dy = y_ - tank_y;
    double distance = std::sqrt(dx * dx + dy * dy);
    
    // Check if distance is less than sum of radii
    return distance < (kRadius + 5); // Assuming tank radius is 5
}

int Projectile::get_x() const {
    return x_;
}

int Projectile::get_y() const {
    return y_;
}

int Projectile::get_radius() const {
    return kRadius;
}