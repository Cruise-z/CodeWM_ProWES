#ifndef TANK_H
#define TANK_H

#include "Projectile.h"
#include <memory>

class Tank {
private:
    int x_position;
    int y_position;

public:
    // Constructor with default position at (0, 0)
    explicit Tank(int x = 0, int y = 0);
    
    // Destructor
    ~Tank() = default;
    
    // Move the tank to a new position
    void move(int new_x, int new_y);
    
    // Fire a projectile from the tank's current position
    std::unique_ptr<Projectile> fire();
    
    // Get the current x position of the tank
    int get_x() const;
    
    // Get the current y position of the tank
    int get_y() const;
};

#endif // TANK_H