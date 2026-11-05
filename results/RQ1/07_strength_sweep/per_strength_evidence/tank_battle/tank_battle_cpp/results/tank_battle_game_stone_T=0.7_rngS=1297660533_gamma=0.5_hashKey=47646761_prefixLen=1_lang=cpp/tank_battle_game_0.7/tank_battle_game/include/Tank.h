#ifndef TANK_H
#define TANK_H

#include "Projectile.h"
#include <memory>

class Tank {
private:
    int x_position;
    int y_position;

public:
    // Constructor with default position at origin
    explicit Tank(int x = 0, int y = 0);
    
    // Delete copy constructor and assignment operator to prevent copying
    Tank(const Tank&) = delete;
    Tank& operator=(const Tank&) = delete;
    
    // Move constructor and assignment operator
    Tank(Tank&& other) noexcept;
    Tank& operator=(Tank&& other) noexcept;
    
    // Destructor
    ~Tank() = default;
    
    // Getters for position
    int get_x() const;
    int get_y() const;
    
    // Move tank to new position
    void move(int new_x, int new_y);
    
    // Fire a projectile from current tank position
    std::unique_ptr<Projectile> fire();
};

#endif // TANK_H