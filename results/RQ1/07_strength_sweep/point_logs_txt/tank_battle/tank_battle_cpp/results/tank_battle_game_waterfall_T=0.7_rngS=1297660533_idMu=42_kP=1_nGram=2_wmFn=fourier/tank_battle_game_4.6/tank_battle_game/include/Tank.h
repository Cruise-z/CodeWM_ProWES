#ifndef TANK_H
#define TANK_H

#include <utility>

class Projectile;

class Tank {
public:
    // Constructor initializes tank at position (0, 0)
    Tank();
    
    // Move the tank to a new position
    void move(int x, int y);
    
    // Get the current position of the tank
    std::pair<int, int> get_position() const;
    
    // Fire a projectile from the tank's current position
    std::unique_ptr<Projectile> fire();

private:
    std::pair<int, int> position_;
};

#endif // TANK_H