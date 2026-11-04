#ifndef PROJECTILE_H
#define PROJECTILE_H

class Tank;

class Projectile {
private:
    int x_;
    int y_;
    static const int SPEED = 1;

public:
    // Default constructor
    Projectile();
    
    // Constructor with initial position
    Projectile(int x, int y);
    
    // Move projectile upward
    void move();
    
    // Check if projectile collides with a tank
    bool check_collision(const Tank& tank) const;
    
    // Get current x position
    int get_x() const;
    
    // Get current y position
    int get_y() const;
};

#endif // PROJECTILE_H