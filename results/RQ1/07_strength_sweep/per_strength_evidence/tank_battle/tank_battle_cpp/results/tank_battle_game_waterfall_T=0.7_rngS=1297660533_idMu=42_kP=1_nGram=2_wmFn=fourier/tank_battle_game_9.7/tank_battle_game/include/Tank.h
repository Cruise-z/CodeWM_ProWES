#ifndef TANK_H
#define TANK_H

#include <utility>

struct Position {
    float x;
    float y;
};

class Tank {
public:
    Tank();
    ~Tank();
    
    Position get_position() const;
    void move(float dx, float dy);
    std::unique_ptr<Projectile> fire();  // Assuming Projectile is defined elsewhere

private:
    Position position_;
};

#endif // TANK_H