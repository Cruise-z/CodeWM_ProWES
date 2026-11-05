#ifndef PROJECTILE_H
#define PROJECTILE_H

class Tank;

class Projectile {
private:
    int x_;
    int y_;
    int dx_;
    int dy_;

public:
    // Constructor with initial position and direction
    Projectile(int x, int y, int dx, int dy);
    
    // Move the projectile according to its direction
    void move();
    
    // Check if projectile collides with a tank
    bool check_collision(const Tank& tank) const;
    
    // Get current x position
    int get_x() const;
    
    // Get current y position
    int get_y() const;
};

#endif // PROJECTILE_H