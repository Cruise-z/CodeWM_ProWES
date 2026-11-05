#ifndef TANK_H
#define TANK_H

class Tank {
private:
    int x_;
    int y_;

public:
    Tank();
    Tank(int x, int y);
    
    void move(int dx, int dy);
    int get_x() const;
    int get_y() const;
};

#endif // TANK_H