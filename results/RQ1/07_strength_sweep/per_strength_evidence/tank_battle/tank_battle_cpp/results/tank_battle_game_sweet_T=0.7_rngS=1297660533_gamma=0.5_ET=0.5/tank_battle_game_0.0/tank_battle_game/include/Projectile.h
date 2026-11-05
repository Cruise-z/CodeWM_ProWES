#ifndef PROJECTILE_H
#define PROJECTILE_H

#include <utility>

class Tank; // Forward declaration

class Projectile {
public:
    // Constructor with default position at (0, 0)
    explicit Projectile(int x = 0, int y = 0);
    
    // Delete copy constructor and assignment operator to prevent copying
    Projectile(const Projectile&) = delete;
    Projectile& operator=(const Projectile&) = delete;
    
    // Move constructor and assignment operator
    Projectile(Projectile&& other) noexcept;
    Projectile& operator=(Projectile&& other) noexcept;
    
    // Destructor
    ~Projectile() = default;
    
    // Move the projectile to a new position
    void move();
    
    // Check if the projectile collides with a tank
    bool check_collision(const Tank& tank) const;
    
    // Get the current position of the projectile
    std::pair<int, int> get_position() const;

private:
    int x_;
    int y_;
};

#endif // PROJECTILE_H