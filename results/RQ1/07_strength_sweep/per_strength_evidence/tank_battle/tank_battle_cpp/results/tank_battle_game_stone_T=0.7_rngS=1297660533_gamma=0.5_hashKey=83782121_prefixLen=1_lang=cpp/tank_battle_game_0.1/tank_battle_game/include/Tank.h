#ifndef TANK_H
#define TANK_H

#include <memory>

// Forward declaration to avoid circular dependencies
class Projectile;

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
    
    // Move the tank to a new position
    void move(int x, int y);
    
    // Get the current position of the tank
    Position get_position() const;
    
    // Fire a projectile from the tank's current position
    std::unique_ptr<Projectile> fire();
};

#endif // TANK_H