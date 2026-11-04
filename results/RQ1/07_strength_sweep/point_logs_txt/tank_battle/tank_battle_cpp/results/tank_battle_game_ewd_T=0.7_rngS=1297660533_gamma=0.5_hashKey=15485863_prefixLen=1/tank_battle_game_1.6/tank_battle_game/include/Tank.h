#ifndef TANK_H
#define TANK_H

// Forward declaration of Position struct
struct Position {
    int x;
    int y;
};

class Tank {
private:
    Position position;

public:
    // Constructor with default position at origin
    Tank();
    
    // Move tank by given offset
    void move(int dx, int dy);
    
    // Get current position of tank
    Position get_position() const;
};

#endif // TANK_H