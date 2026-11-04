#ifndef TANK_H
#define TANK_H

class Tank {
private:
    int x_;
    int y_;

public:
    // Default constructor
    Tank();
    
    // Constructor with initial position
    Tank(int x, int y);
    
    // Move the tank by dx and dy
    void move(int dx, int dy);
    
    // Get current x position
    int get_x() const;
    
    // Get current y position
    int get_y() const;
};

#endif // TANK_H