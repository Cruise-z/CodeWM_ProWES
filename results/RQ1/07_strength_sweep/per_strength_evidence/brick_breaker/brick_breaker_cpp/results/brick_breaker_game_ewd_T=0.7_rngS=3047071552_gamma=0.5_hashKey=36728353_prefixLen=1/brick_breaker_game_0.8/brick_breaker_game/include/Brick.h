#ifndef BRICK_H
#define BRICK_H

class Brick {
private:
    int x_;
    int y_;
    int width_;
    int height_;
    bool alive_;

public:
    Brick(int x = 0, int y = 0, int width = 20, int height = 20);
    
    void destroy();
    bool isAlive() const;
    
    int getX() const;
    int getY() const;
    int getWidth() const;
    int getHeight() const;
    
    void setX(int x);
    void setY(int y);
};

#endif // BRICK_H