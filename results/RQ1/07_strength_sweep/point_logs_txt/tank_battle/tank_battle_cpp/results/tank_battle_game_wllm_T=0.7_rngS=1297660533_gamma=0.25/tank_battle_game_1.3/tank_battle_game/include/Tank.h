#ifndef TANK_H
#define TANK_H

#include <memory>

// Forward declaration to avoid circular dependency
class Projectile;

struct Position {
    int x;
    int y;
    
    Position(int x_val = 0, int y_val = 0) : x(x_val), y(y_val) {}
};

class Tank {
private:
    Position position;
    static const int MOVE_DISTANCE = 10;
    static const int FIRE_DISTANCE = 10;

public:
    Tank();
    ~Tank() = default;
    
    // Move the tank by MOVE_DISTANCE units in the specified direction
    void move(int dx, int dy);
    
    // Fire a projectile from the current position
    std::unique_ptr<Projectile> fire();
    
    // Get the current position of the tank
    Position get_position() const;
};

#endif // TANK_H