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
    
    // Brick destruction function
    void destroy();
    
    // Reset brick position and state
    void reset(int x, int y);
};

#endif // BRICK_H