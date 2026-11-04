#ifndef PADDLE_H
#define PADDLE_H

class Paddle {
public:
    Paddle() = default;
    virtual ~Paddle() = default;
    
    // Move the paddle according to its current velocity
    virtual void move();
    
    // Get the current x position of the paddle
    virtual float getX() const;
    
    // Get the current y position of the paddle
    virtual float getY() const;
    
    // Set the x position of the paddle
    virtual void setX(float x);
    
    // Set the y position of the paddle
    virtual void setY(float y);
    
    // Get the width of the paddle
    virtual float getWidth() const;
    
    // Get the height of the paddle
    virtual float getHeight() const;
    
    // Set the width of the paddle
    virtual void setWidth(float width);
    
    // Set the height of the paddle
    virtual void setHeight(float height);
    
    // Get the horizontal velocity of the paddle
    virtual float getVelocityX() const;
    
    // Set the horizontal velocity of the paddle
    virtual void setVelocityX(float vx);

private:
    float x_ = 0.0f;       // x position
    float y_ = 0.0f;       // y position
    float width_ = 100.0f; // width
    float height_ = 20.0f; // height
    float vx_ = 5.0f;      // horizontal velocity
};

#endif // PADDLE_H