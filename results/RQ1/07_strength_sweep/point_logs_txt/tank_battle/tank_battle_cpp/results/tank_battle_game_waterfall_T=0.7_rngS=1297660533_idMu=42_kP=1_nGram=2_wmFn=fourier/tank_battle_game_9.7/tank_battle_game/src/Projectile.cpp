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
    auto tank_pos = tank.get_position();
    const float collision_distance = 1.0f; // Hardcoded collision distance for simplicity
    
    float dx = position_.x - tank_pos.x;
    float dy = position_.y - tank_pos.y;
    float distance_squared = dx * dx + dy * dy;
    
    return distance_squared <= collision_distance * collision_distance;
}