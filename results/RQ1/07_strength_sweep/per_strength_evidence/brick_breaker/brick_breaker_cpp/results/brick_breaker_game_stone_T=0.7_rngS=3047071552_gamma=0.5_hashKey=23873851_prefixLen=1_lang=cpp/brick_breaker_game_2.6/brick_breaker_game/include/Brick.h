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
    // Constructor with default values
    explicit Brick(int x = 0, int y = 0, int width = 50, int height = 20, bool alive = true);
    
    // Getters
    int getX() const;
    int getY() const;
    int getWidth() const;
    int getHeight() const;
    bool isAlive() const;
    
    // Setters
    void setPosition(int x, int y);
    void setDimensions(int width, int height);
    void setAlive(bool alive);
    
    // Brick destruction logic
    void destroy();
};

#endif // BRICK_H