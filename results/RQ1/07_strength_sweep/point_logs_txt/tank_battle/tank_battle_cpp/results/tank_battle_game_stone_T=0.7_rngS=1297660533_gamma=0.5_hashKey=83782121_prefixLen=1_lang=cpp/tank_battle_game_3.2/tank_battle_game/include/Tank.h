#ifndef TANK_H
#define TANK_H

#include "Projectile.h"
#include <memory>

class Tank {
public:
    // Constructor with default position (0, 0)
    explicit Tank(int x = 0, int y = 0);
    
    // Move the tank to a new position
    void move(int new_x, int new_y);
    
    // Fire a projectile from the tank's current position
    std::unique_ptr<Projectile> fire(int target_x, int target_y);
    
    // Get the current position of the tank
    int get_x() const;
    int get_y() const;

private:
    int x_;
    int y_;
};

#endif // TANK_H