#ifndef PROJECTILE_H
#define PROJECTILE_H

#include <memory>

class Tank; // Forward declaration to avoid circular dependency

class Projectile {
private:
    int x_position;
    int y_position;
    static constexpr int SPEED = 5;  // Default speed of projectile
    static constexpr int COLLISION_RADIUS = 5;  // Collision detection radius

public:
    // Constructor with initial position
    explicit Projectile(int x, int y);
    
    // Delete copy constructor and assignment operator to prevent copying
    Projectile(const Projectile&) = delete;
    Projectile& operator=(const Projectile&) = delete;
    
    // Move constructor and assignment operator
    Projectile(Projectile&& other) noexcept;
    Projectile& operator=(Projectile&& other) noexcept;
    
    // Destructor
    ~Projectile() = default;
    
    // Getters for position
    int get_x() const;
    int get_y() const;
    
    // Move projectile forward
    void move();
    
    // Check collision with a tank
    bool check_collision(const Tank& tank) const;
};

#endif // PROJECTILE_H