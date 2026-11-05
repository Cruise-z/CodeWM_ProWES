#ifndef PROJECTILE_H
#define PROJECTILE_H

// Forward declaration of Position struct
struct Position {
    int x;
    int y;
};

class Tank; // Forward declaration

class Projectile {
private:
    Position position;
    static const int SPEED = 1; // Projectile moves one unit per step

public:
    // Constructor initializes projectile at given position
    explicit Projectile(int x, int y);
    
    // Move projectile upward (positive y direction)
    void move();
    
    // Get current position of projectile
    Position get_position() const;
    
    // Check if projectile collides with a tank
    bool check_collision(const Tank& tank) const;
};

#endif // PROJECTILE_H