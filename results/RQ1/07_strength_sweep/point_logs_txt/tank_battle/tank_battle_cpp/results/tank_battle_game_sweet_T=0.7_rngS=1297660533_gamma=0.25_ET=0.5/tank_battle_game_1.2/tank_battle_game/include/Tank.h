#ifndef TANK_H
#define TANK_H

#include "Projectile.h"
#include <memory>

struct Position {
    int x;
    int y;
};

class Tank {
public:
    Tank();
    ~Tank() = default;
    
    void move(int dx, int dy);
    std::unique_ptr<Projectile> fire();
    Position get_position() const;

private:
    Position position_;
};

#endif // TANK_H