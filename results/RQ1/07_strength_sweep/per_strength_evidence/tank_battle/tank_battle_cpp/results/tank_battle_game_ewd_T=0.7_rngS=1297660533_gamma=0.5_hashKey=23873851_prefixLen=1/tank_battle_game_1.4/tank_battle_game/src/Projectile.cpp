#include "Projectile.h"

Projectile::Projectile(int x, int y, int dx, int dy) 
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

void Projectile::move() {
    x_ += dx_;
    y_ += dy_;
}

bool Projectile::check_collision(int target_x, int target_y, int target_width, int target_height) {
    // Simple rectangle collision detection
    return (x_ >= target_x && x_ <= target_x + target_width &&
            y_ >= target_y && y_ <= target_y + target_height);
}

int Projectile::get_x() const {
    return x_;
}

int Projectile::get_y() const {
    return y_;
}