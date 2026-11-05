#ifndef PROJECTILE_H
#define PROJECTILE_H

#include "Projectile.h"

struct Position {
    int x;
    int y;
};

class Projectile {
private:
    Position position;
    static constexpr int DEFAULT_X = 0;
    static constexpr int DEFAULT_Y = 0;

public:
    Projectile();
    Projectile(int x, int y);
    ~Projectile() = default;
    
    void move(int dx, int dy);
    bool check_collision(int x, int y) const;
    Position get_position() const;
};

#endif // PROJECTILE_H