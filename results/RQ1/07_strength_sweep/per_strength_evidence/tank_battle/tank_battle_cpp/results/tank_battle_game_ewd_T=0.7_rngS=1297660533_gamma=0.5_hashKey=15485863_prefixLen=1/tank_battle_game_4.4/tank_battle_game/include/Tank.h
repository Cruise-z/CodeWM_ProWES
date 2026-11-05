#ifndef TANK_H
#define TANK_H

class Projectile;

class Tank {
private:
    int position_;

public:
    Tank();
    ~Tank() = default;
    
    void move();
    Projectile* fire();
    int get_position() const;
};

#endif // TANK_H