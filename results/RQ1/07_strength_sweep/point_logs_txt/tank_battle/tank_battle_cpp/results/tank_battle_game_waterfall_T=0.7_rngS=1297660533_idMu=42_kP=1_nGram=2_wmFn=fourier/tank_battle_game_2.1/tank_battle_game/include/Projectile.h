#ifndef PROJECTILE_H
#define PROJECTILE_H

#include <utility>

class Projectile {
public:
    // Constructor with default position at (0, 0)
    explicit Projectile(int x = 0, int y = 0);
    
    // Disable copy constructor and assignment operator
    Projectile(const Projectile&) = delete;
    Projectile& operator=(const Projectile&) = delete;
    
    // Move the projectile to a new position
    void move(int new_x, int new_y);
    
    // Get the current position of the projectile
    std::pair<int, int> get_position() const;
    
    // Check if the projectile collides with a given position
    bool check_collision(int target_x, int target_y) const;

private:
    int x_;
    int y_;
};

#endif // PROJECTILE_H