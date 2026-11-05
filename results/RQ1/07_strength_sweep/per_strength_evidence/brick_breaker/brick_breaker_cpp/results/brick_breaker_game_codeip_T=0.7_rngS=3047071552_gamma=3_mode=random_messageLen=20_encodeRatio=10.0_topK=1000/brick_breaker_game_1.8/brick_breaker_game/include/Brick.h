#ifndef BRICK_H
#define BRICK_H

class Brick {
private:
    int x_;
    int y_;
    int width_;
    int height_;
    bool destroyed_;

public:
    Brick(int x = 0, int y = 0, int width = 50, int height = 20);
    
    void destroy();
    bool isDestroyed() const;
    
    int getX() const;
    int getY() const;
    int getWidth() const;
    int getHeight() const;
    
    void setX(int x);
    void setY(int y);
    void setWidth(int width);
    void setHeight(int height);
};

#endif // BRICK_H