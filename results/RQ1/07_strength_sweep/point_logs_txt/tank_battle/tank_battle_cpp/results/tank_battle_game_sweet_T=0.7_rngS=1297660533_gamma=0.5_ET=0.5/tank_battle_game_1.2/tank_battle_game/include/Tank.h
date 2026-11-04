#ifndef TANK_H
#define TANK_H

#include "Projectile.h"
#include <memory>

struct Position {
    int x;
    int y;
};

class Tank {
private:
    Position position;
    static constexpr int DEFAULT_X = 0;
    static constexpr int DEFAULT_Y = 0;

public:
    Tank();
    ~Tank() = default;
    
    void move(int dx, int dy);
    std::unique_ptr<Projectile> fire();
    Position get_position() const;
};

#endif // TANK_H