#ifndef PROJECTILE_H
#define PROJECTILE_H

#include "Tank.h"
#include <memory>

// Forward declaration to avoid circular dependencies
class Tank;

struct Position {
    int x;
    int y;
};

class Projectile {
private:
    Position position_;
    static constexpr int kDefaultSpeed_ = 10;

public:
    // Constructor that initializes projectile at given position
    explicit Projectile(int x, int y);
    
    // Move the projectile upward (default direction)
    void move();
    
    // Get current position of the projectile
    Position get_position() const;
    
    // Check if projectile collides with a target at given coordinates
    bool check_collision(int target_x, int target_y) const;
};

#endif // PROJECTILE_H