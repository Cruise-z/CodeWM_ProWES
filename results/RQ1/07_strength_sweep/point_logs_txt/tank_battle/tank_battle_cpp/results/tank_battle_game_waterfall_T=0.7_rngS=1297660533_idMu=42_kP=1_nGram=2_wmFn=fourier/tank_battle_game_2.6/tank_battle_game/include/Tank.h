#ifndef TANK_H
#define TANK_H

#include "Projectile.h"
#include <memory>

class Tank {
private:
    int x_;
    int y_;
    static const int DEFAULT_X = 0;
    static const int DEFAULT_Y = 0;

public:
    // Constructor with default values
    explicit Tank(int x = DEFAULT_X, int y = DEFAULT_Y);
    
    // Copy constructor
    Tank(const Tank& other);
    
    // Assignment operator
    Tank& operator=(const Tank& other);
    
    // Move constructor
    Tank(Tank&& other) noexcept;
    
    // Move assignment operator
    Tank& operator=(Tank&& other) noexcept;
    
    // Destructor
    ~Tank() = default;
    
    // Move the tank to a new position
    void move(int new_x, int new_y);
    
    // Fire a projectile from the tank's current position
    std::unique_ptr<Projectile> fire();
    
    // Get the current position of the tank
    int get_x() const;
    int get_y() const;
};

#endif // TANK_H