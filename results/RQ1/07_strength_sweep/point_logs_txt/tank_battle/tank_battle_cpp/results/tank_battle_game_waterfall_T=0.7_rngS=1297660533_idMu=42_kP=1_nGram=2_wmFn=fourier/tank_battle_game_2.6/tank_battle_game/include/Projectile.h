#ifndef PROJECTILE_H
#define PROJECTILE_H

#include <memory>

class Projectile {
private:
    int x_;
    int y_;
    static const int DEFAULT_X = 0;
    static const int DEFAULT_Y = 0;

public:
    // Constructor with default values
    explicit Projectile(int x = DEFAULT_X, int y = DEFAULT_Y);
    
    // Copy constructor
    Projectile(const Projectile& other);
    
    // Assignment operator
    Projectile& operator=(const Projectile& other);
    
    // Move constructor
    Projectile(Projectile&& other) noexcept;
    
    // Move assignment operator
    Projectile& operator=(Projectile&& other) noexcept;
    
    // Destructor
    ~Projectile() = default;
    
    // Move the projectile to a new position
    void move(int new_x, int new_y);
    
    // Get the current position of the projectile
    int get_x() const;
    int get_y() const;
    
    // Check if this projectile collides with another projectile
    bool check_collision(const Projectile& other) const;
};

#endif // PROJECTILE_H