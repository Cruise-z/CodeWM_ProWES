#ifndef PROJECTILE_H
#define PROJECTILE_H

class Projectile {
private:
    int x_;
    int y_;
    int dx_;
    int dy_;

public:
    Projectile(int x, int y, int dx, int dy);
    ~Projectile() = default;
    
    void move();
    bool check_collision(int target_x, int target_y, int target_width, int target_height);
    
    int get_x() const;
    int get_y() const;
};

#endif // PROJECTILE_H