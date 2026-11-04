#ifndef BALL_H
#define BALL_H

class Ball {
private:
    int x_;
    int y_;
    int dx_;
    int dy_;
    int radius_;

public:
    // Constructor with default values
    explicit Ball(int x = 0, int y = 0, int dx = 5, int dy = 5, int radius = 10);
    
    // Getters
    int getX() const;
    int getY() const;
    int getDX() const;
    int getDY() const;
    int getRadius() const;
    
    // Setters
    void setX(int x);
    void setY(int y);
    void setDX(int dx);
    void setDY(int dy);
    void setPosition(int x, int y);
    
    // Movement logic
    void move();
};

#endif // BALL_H