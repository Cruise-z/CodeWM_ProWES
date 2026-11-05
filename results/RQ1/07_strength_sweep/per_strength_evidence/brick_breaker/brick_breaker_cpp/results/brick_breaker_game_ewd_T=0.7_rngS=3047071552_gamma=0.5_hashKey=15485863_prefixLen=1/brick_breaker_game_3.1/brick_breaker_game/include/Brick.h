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
    void setPosition(int x, int y);
    void setSize(int width, int height);
    
    // Brick state management
    void destroy();
    void restore();
};

#endif // BRICK_H