#ifndef PROJECTILE_H
#define PROJECTILE_H

#include <utility>

class Tank;  // Forward declaration

class Projectile {
public:
    // Constructor that takes start and target positions
    Projectile(int start_x, int start_y, int target_x, int target_y);
    
    // Move the projectile towards its target
    void move();
    
    // Check if the projectile has reached its target
    bool is_at_target() const;
    
    // Check collision with a tank
    bool check_collision(const Tank& tank) const;
    
    // Get the current position of the projectile
    std::pair<int, int> get_position() const;
    
    // Get the target position of the projectile
    std::pair<int, int> get_target() const;

private:
    int start_x_;
    int start_y_;
    int target_x_;
    int target_y_;
    int current_x_;
    int current_y_;
    static constexpr float SPEED = 1.0f;  // Speed factor for movement
};

#endif // PROJECTILE_H