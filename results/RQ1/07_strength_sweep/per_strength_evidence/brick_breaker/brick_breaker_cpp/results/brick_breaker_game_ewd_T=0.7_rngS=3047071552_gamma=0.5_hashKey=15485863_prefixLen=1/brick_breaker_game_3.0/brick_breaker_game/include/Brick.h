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
    Brick(int x = 0, int y = 0, int width = 0, int height = 0);
    
    void destroy();
    bool isAlive() const;
    
    int getX() const;
    int getY() const;
    int getWidth() const;
    int getHeight() const;
};

#endif // BRICK_H