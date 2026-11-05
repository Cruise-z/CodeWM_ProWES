#ifndef PROJECTILE_H
#define PROJECTILE_H

class Projectile {
private:
    int x_;
    int y_;
    int direction_;  // in degrees, 0 = right, 90 = up, 180 = left, 270 = down
    static constexpr int SPEED = 1;  // Pixels per move

public:
    // Constructor
    explicit Projectile(int x, int y, int direction);
    
    // Move the projectile one step in its current direction
    void move();
    
    // Check if the projectile collides with a target at given coordinates
    bool check_collision(int target_x, int target_y) const;
    
    // Getters
    int get_x() const;
    int get_y() const;
    int get_direction() const;
};

#endif // PROJECTILE_H