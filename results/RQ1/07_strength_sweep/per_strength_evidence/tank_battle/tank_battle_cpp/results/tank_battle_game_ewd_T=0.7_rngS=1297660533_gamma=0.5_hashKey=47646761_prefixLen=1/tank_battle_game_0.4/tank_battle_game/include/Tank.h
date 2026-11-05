#ifndef TANK_H
#define TANK_H

#include "Projectile.h"
#include <memory>

class Tank {
private:
    int x_;
    int y_;
    static const int kSpeed = 5;

public:
    explicit Tank(int x = 0, int y = 0);
    
    void move_up();
    void move_down();
    void move_left();
    void move_right();
    
    std::unique_ptr<Projectile> fire();
    
    int get_x() const;
    int get_y() const;
};

#endif // TANK_H