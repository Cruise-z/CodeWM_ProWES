#include "Projectile.h"
#include "Tank.h"

Projectile::Projectile() : x_(0), y_(0), dx_(0), dy_(0) {}

Projectile::Projectile(int x, int y, int dx, int dy) 
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

void Projectile::move() {
    x_ += dx_;
    y_ += dy_;
}

bool Projectile::check_collision(const Tank& tank) const {
    return (x_ == tank.get_x() && y_ == tank.get_y());
}

int Projectile::get_x() const {
    return x_;
}

int Projectile::get_y() const {
    return y_;
}