#ifndef PROJECTILE_H
#define PROJECTILE_H

#include <memory>

class Tank; // Forward declaration to avoid circular dependency

class Projectile {
private:
    int x_position;
    int y_position;
    static constexpr int SPEED = 5;  // Default speed of the projectile
    static constexpr int COLLISION_RADIUS = 5;  // Radius for collision detection

public:
    // Constructor with initial position
    explicit Projectile(int x, int y);
    
    // Destructor
    ~Projectile() = default;
    
    // Move the projectile forward
    void move();
    
    // Check if this projectile collides with a given tank
    bool check_collision(const Tank& tank) const;
    
    // Get the current x position of the projectile
    int get_x() const;
    
    // Get the current y position of the projectile
    int get_y() const;
};

#endif // PROJECTILE_H