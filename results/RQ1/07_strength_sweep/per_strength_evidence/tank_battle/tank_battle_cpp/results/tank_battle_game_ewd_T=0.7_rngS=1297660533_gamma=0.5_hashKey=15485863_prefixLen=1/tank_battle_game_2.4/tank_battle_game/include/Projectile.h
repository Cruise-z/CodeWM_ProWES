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
    Projectile();
    Projectile(int x, int y, int dx, int dy);
    
    void move();
    bool check_collision(const Tank& tank) const;
    int get_x() const;
    int get_y() const;
};

#endif // PROJECTILE_H