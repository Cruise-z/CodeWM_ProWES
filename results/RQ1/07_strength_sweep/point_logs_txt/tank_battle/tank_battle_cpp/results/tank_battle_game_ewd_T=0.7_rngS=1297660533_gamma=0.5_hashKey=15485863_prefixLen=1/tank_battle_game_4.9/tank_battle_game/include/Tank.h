#ifndef TANK_H
#define TANK_H

class Projectile;

class Tank {
public:
    Tank();
    ~Tank();
    
    void move();
    Projectile* fire();
    int get_position() const;
    
private:
    int position_;
};

#endif // TANK_H