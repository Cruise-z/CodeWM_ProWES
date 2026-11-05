#ifndef PADDLE_H
#define PADDLE_H

class Paddle {
public:
    // Constructor with default values
    Paddle(int x = 0, int y = 0, int width = 100, int height = 20);
    
    // Destructor
    ~Paddle() = default;
    
    // Move the paddle left
    void moveLeft();
    
    // Move the paddle right
    void moveRight();
    
    // Getters for paddle position
    int getX() const;
    int getY() const;
    
    // Getters for paddle dimensions
    int getWidth() const;
    int getHeight() const;

private:
    int x_;      // X coordinate of the paddle
    int y_;      // Y coordinate of the paddle
    int width_;  // Width of the paddle
    int height_; // Height of the paddle
};

#endif // PADDLE_H