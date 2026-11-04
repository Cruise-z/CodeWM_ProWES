#ifndef PADDLE_H
#define PADDLE_H

class Paddle {
private:
    int x_;
    int y_;
    int width_;
    int height_;

public:
    // Constructor with default values
    explicit Paddle(int x = 0, int y = 0, int width = 100, int height = 20);
    
    // Getters
    int getX() const;
    int getY() const;
    int getWidth() const;
    int getHeight() const;
    
    // Movement functions
    void moveLeft();
    void moveRight();
    
    // Reset position
    void reset(int x, int y);
};

#endif // PADDLE_H