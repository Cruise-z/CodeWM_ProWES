#ifndef PROJECTILE_H
#define PROJECTILE_H

#include <utility>

class Tank;

class Projectile {
public:
    // Constructor initializes projectile at a given position
    explicit Projectile(int x, int y);
    
    // Move the projectile one step forward
    void move();
    
    // Get the current position of the projectile
    std::pair<int, int> get_position() const;
    
    // Check if the projectile collides with a tank
    bool check_collision(const Tank& tank) const;

private:
    std::pair<int, int> position_;
};

#endif // PROJECTILE_H