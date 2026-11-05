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
    Position position;
    static constexpr int DEFAULT_X = 0;
    static constexpr int DEFAULT_Y = 0;
    static constexpr int MOVE_DELTA = 1;  // Movement delta per step

public:
    // Constructor with optional initial position
    explicit Projectile(int x = DEFAULT_X, int y = DEFAULT_Y);
    
    // Default destructor
    ~Projectile() = default;
    
    // Move the projectile upward (y increases)
    void move();
    
    // Get the current position of the projectile
    Position get_position() const;
    
    // Check if the projectile collides with a given position
    bool check_collision(int x, int y) const;
};

#endif // PROJECTILE_H