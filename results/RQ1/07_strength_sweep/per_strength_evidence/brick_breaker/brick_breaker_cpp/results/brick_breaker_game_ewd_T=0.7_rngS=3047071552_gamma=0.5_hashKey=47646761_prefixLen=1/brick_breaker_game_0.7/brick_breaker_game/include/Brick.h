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
    Brick(int x = 0, int y = 0, int width = 0, int height = 0);
    
    void destroy();
    bool isDestroyed() const;
    
    // Getters
    int getX() const;
    int getY() const;
    int getWidth() const;
    int getHeight() const;
    
    // Setters
    void setX(int x);
    void setY(int y);
    void setWidth(int width);
    void setHeight(int height);
};

#endif // BRICK_H