#ifndef PROJECTILE_H
#define PROJECTILE_H

class Projectile {
private:
    int x_;
    int y_;

public:
    // Constructor with default position at (0, 0)
    explicit Projectile(int x = 0, int y = 0);
    
    // Move the projectile to a new position
    void move(int new_x, int new_y);
    
    // Check if this projectile collides with another projectile
    bool check_collision(const Projectile& other) const;
    
    // Get the current position of the projectile
    int get_x() const;
    int get_y() const;
};

#endif // PROJECTILE_H