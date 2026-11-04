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
    // Constructor with default values
    explicit Brick(int x = 0, int y = 0, int width = 50, int height = 20);
    
    // Getters
    int getX() const;
    int getY() const;
    int getWidth() const;
    int getHeight() const;
    bool isDestroyed() const;
    
    // Setters
    void setX(int x);
    void setY(int y);
    void setPosition(int x, int y);
    
    // Brick destruction logic
    void destroy();
};

#endif // BRICK_H