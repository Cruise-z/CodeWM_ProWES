#ifndef PROJECTILE_H
#define PROJECTILE_H

class Projectile {
private:
    int x_;
    int y_;
    int direction_;  // in degrees
    int speed_;

public:
    // Constructor with default position, direction and speed
    explicit Projectile(int x = 0, int y = 0, int direction = 0, int speed = 5);
    
    // Move the projectile forward
    void move();
    
    // Check if the projectile collides with a target at given coordinates
    bool check_collision(int target_x, int target_y);
    
    // Get projectile position
    int get_x() const;
    int get_y() const;
    
    // Get projectile direction
    int get_direction() const;
    
    // Get projectile speed
    int get_speed() const;
};

#endif // PROJECTILE_H