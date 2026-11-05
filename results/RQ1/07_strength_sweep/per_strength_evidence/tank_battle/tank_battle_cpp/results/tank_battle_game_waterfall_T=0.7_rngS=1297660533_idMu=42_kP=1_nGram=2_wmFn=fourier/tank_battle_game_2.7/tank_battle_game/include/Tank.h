#ifndef TANK_H
#define TANK_H

#include "Projectile.h"
#include <memory>

class Tank {
public:
    // Constructor initializes tank at given position
    explicit Tank(int x = 0, int y = 0);
    
    // Disable copy constructor and assignment operator
    Tank(const Tank&) = delete;
    Tank& operator=(const Tank&) = delete;
    
    // Move tank to a new position
    void move(int new_x, int new_y);
    
    // Fire a projectile from current tank position
    std::unique_ptr<Projectile> fire();
    
    // Get current tank position
    int get_x() const;
    int get_y() const;

private:
    int x_;
    int y_;
};

#endif // TANK_H