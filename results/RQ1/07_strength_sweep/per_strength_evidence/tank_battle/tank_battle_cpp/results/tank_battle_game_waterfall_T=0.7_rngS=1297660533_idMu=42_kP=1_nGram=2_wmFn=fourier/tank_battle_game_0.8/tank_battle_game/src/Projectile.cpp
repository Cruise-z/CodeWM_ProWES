#include "Projectile.h"

Projectile::Projectile(int start_x, int start_y, int target_x, int target_y)
    : position_{start_x, start_y}, target_{target_x, target_y} {}

Projectile::~Projectile() = default;

Point Projectile::get_position() const {
    return position_;
}

void Projectile::move() {
    // Move towards target position
    if (position_.x < target_.x) {
        position_.x += STEP_SIZE;
    } else if (position_.x > target_.x) {
        position_.x -= STEP_SIZE;
    }
    
    if (position_.y < target_.y) {
        position_.y += STEP_SIZE;
    } else if (position_.y > target_.y) {
        position_.y -= STEP_SIZE;
    }
}

bool Projectile::check_collision(int target_x, int target_y) const {
    return (position_.x == target_x && position_.y == target_y);
}