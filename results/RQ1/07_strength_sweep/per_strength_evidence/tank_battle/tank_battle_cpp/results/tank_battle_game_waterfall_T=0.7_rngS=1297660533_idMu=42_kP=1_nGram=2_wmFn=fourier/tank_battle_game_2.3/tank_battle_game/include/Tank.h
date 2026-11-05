#ifndef TANK_H
#define TANK_H

#include "Projectile.h"
#include <memory>

class Tank {
private:
    int x_;
    int y_;
    int direction_;  // in degrees

public:
    // Constructor with default position and direction
    explicit Tank(int x = 0, int y = 0, int direction = 0);
    
    // Move the tank forward
    void move();
    
    // Fire a projectile from the tank
    std::unique_ptr<Projectile> fire();
    
    // Get tank position
    int get_x() const;
    int get_y() const;
    
    // Get tank direction
    int get_direction() const;
};

#endif // TANK_H