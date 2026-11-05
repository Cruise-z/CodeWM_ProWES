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
    Position position_;
    static constexpr int kDefaultSpeed_ = 5;

public:
    Tank();
    ~Tank() = default;
    
    // Move the tank by specified offset
    void move(int dx, int dy);
    
    // Get current position of the tank
    Position get_position() const;
    
    // Fire a projectile from the tank's current position
    std::unique_ptr<Projectile> fire();
};

#endif // TANK_H