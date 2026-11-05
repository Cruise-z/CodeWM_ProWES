#ifndef PROJECTILE_H
#define PROJECTILE_H

#include <memory>

class Projectile {
public:
    // Constructor initializes projectile at given position
    explicit Projectile(int x = 0, int y = 0);
    
    // Disable copy constructor and assignment operator
    Projectile(const Projectile&) = delete;
    Projectile& operator=(const Projectile&) = delete;
    
    // Move projectile to a new position
    void move(int new_x, int new_y);
    
    // Get current projectile position
    int get_x() const;
    int get_y() const;
    
    // Check if this projectile collides with another projectile
    bool check_collision(const Projectile& other) const;

private:
    int x_;
    int y_;
};

#endif // PROJECTILE_H