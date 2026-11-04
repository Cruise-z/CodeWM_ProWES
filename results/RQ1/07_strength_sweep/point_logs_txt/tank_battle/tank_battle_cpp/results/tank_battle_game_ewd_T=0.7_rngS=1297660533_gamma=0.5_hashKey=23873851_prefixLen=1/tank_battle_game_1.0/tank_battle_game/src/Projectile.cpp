#include "Projectile.h"

Projectile::Projectile(int x, int y, int dx, int dy) 
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

void Projectile::move() {
    x_ += dx_;
    y_ += dy_;
}

bool Projectile::check_collision(int target_x, int target_y, int target_width, int target_height) {
    // Simple rectangle collision detection
    int projectile_right = x_ + 1;   // Assuming projectile width is 1
    int projectile_bottom = y_ + 1;  // Assuming projectile height is 1
    
    int target_right = target_x + target_width;
    int target_bottom = target_y + target_height;
    
    return (x_ >= target_x && x_ <= target_right &&
            y_ >= target_y && y_ <= target_bottom);
}

int Projectile::get_x() const {
    return x_;
}

int Projectile::get_y() const {
    return y_;
}