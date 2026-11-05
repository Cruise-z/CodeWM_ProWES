#ifndef PROJECTILE_H
#define PROJECTILE_H

#include "Tank.h"
#include <memory>

// Forward declaration to avoid circular dependency
class Tank;

struct Position {
    int x;
    int y;
    
    Position(int x_val = 0, int y_val = 0) : x(x_val), y(y_val) {}
};

class Projectile {
private:
    Position position;
    static const int MOVE_DISTANCE = 1;
    static const int COLLISION_THRESHOLD = 5;

public:
    // Constructor that initializes projectile at given position
    explicit Projectile(int x, int y);
    ~Projectile() = default;
    
    // Move the projectile upward by MOVE_DISTANCE units
    void move();
    
    // Check if projectile has collided with a target at given coordinates
    bool check_collision(int target_x, int target_y) const;
    
    // Get the current position of the projectile
    Position get_position() const;
};

#endif // PROJECTILE_H