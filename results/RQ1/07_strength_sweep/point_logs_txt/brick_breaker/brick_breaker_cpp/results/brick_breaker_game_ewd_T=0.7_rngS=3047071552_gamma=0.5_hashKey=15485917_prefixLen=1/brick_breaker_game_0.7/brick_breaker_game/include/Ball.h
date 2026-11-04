#ifndef BALL_H
#define BALL_H

class Ball {
private:
    int x_;
    int y_;
    int dx_;
    int dy_;
    int width_;
    int height_;

public:
    // Constructor with default values
    explicit Ball(int x = 0, int y = 0, int dx = 5, int dy = 5, int width = 10, int height = 10);
    
    // Getters
    int getX() const;
    int getY() const;
    int getDX() const;
    int getDY() const;
    int getWidth() const;
    int getHeight() const;
    
    // Setters
    void setPosition(int x, int y);
    void setVelocity(int dx, int dy);
    
    // Movement logic
    void move();
};

#endif // BALL_H