#ifndef PROJECTILE_H
#define PROJECTILE_H

class Projectile {
private:
    int position_;

public:
    explicit Projectile(int initial_position = 0);
    ~Projectile() = default;
    
    void move();
    bool check_collision(int target_position) const;
    int get_position() const;
};

#endif // PROJECTILE_H