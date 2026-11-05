#ifndef TANK_H
#define TANK_H

#include "Projectile.h"
#include <memory>

class Tank {
private:
    int x_;
    int y_;
    int direction_;  // in degrees, 0 = right, 90 = up, 180 = left, 270 = down

public:
    // Constructor with default position at origin
    explicit Tank(int x = 0, int y = 0);
    
    // Move the tank one step in its current direction
    void move();
    
    // Fire a projectile in the current direction
    std::unique_ptr<Projectile> fire();
    
    // Getters
    int get_x() const;
    int get_y() const;
    int get_direction() const;
    
    // Setters
    void set_position(int x, int y);
    void set_direction(int direction);
};

#endif // TANK_H