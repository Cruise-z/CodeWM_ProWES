#ifndef PROJECTILE_H
#define PROJECTILE_H

#include <memory>

struct Position {
    int x;
    int y;
};

class Projectile {
public:
    Projectile(int x, int y);
    ~Projectile() = default;
    
    void move();
    bool check_collision(int target_x, int target_y) const;
    Position get_position() const;

private:
    Position position_;
};

#endif // PROJECTILE_H