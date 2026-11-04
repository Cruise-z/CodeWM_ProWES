#ifndef PROJECTILE_H
#define PROJECTILE_H

#include <utility>

class Tank; // Forward declaration

class Projectile {
private:
    int x_;
    int y_;
    static const int kSpeed = 10;
    static const int kRadius = 2;

public:
    explicit Projectile(int x, int y);
    
    void move();
    bool check_collision(const Tank& tank) const;
    
    int get_x() const;
    int get_y() const;
    int get_radius() const;
};

#endif // PROJECTILE_H