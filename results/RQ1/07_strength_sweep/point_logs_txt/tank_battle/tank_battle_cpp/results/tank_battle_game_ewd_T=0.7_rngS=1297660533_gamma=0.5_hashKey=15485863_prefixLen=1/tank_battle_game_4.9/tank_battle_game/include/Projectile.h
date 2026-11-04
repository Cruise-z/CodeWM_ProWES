#ifndef PROJECTILE_H
#define PROJECTILE_H

class Projectile {
public:
    explicit Projectile(int initial_position = 0);
    ~Projectile();
    
    void move();
    bool check_collision(int position) const;
    int get_position() const;
    
private:
    int position_;
};

#endif // PROJECTILE_H