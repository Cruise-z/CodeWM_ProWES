#ifndef PROJECTILE_H
#define PROJECTILE_H

#include "Tank.h"
#include <utility>

struct Position {
    float x;
    float y;
};

class Projectile {
public:
    Projectile(float start_x, float start_y, float dx, float dy);
    ~Projectile();
    
    Position get_position() const;
    void move();
    bool check_collision(const Tank& tank) const;

private:
    Position position_;
    Position velocity_;
};

#endif // PROJECTILE_H