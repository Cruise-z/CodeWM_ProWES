#ifndef PROJECTILE_H
#define PROJECTILE_H

class Projectile {
public:
    Projectile();
    ~Projectile();
    
    void move();
    bool check_collision();
};

#endif // PROJECTILE_H