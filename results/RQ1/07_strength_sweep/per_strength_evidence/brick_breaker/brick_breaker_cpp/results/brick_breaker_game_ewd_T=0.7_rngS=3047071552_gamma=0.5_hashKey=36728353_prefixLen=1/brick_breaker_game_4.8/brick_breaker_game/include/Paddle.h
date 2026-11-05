#ifndef PADDLE_H
#define PADDLE_H

class Paddle {
public:
    // Constructor with default position
    Paddle();
    
    // Move the paddle left
    void moveLeft();
    
    // Move the paddle right
    void moveRight();
    
    // Get the current x position of the paddle
    float getX() const;
    
    // Get the current y position of the paddle
    float getY() const;
    
    // Set the position of the paddle
    void setPosition(float x, float y);
    
    // Get the width of the paddle
    float getWidth() const;
    
    // Get the height of the paddle
    float getHeight() const;

private:
    float x_;       // Current x position
    float y_;       // Current y position
    float width_;   // Width of the paddle
    float height_;  // Height of the paddle
};

#endif // PADDLE_H