#ifndef TANK_H
#define TANK_H

class Tank {
private:
    int x_;
    int y_;
    int speed_;

public:
    Tank();
    ~Tank() = default;
    
    void move(int dx, int dy);
    void fire();
    
    int get_x() const;
    int get_y() const;
    int get_speed() const;
};

#endif // TANK_H