#include "Projectile.h"
#include <cmath>

Projectile::Projectile(float start_x, float start_y, float dx, float dy)
    : position_({start_x, start_y}), velocity_({dx, dy}) {}

Projectile::~Projectile() = default;

Position Projectile::get_position() const {
    return position_;
}

void Projectile::move() {
    position_.x += velocity_.x;
    position_.y += velocity_.y;
}

bool Projectile::check_collision(const Tank& tank) const {
    Position tank_pos = tank.get_position();
    const float distance_squared = 
        (position_.x - tank_pos.x) * (position_.x - tank_pos.x) +
        (position_.y - tank_pos.y) * (position_.y - tank_pos.y);
    
    // Assume tank radius is 1.0f for collision detection
    const float tank_radius = 1.0f;
    const float collision_distance_squared = tank_radius * tank_radius;
    
    return distance_squared <= collision_distance_squared;
}