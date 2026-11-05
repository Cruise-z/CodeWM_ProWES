#ifndef PADDLE_H
#define PADDLE_H

class Paddle {
public:
    // Constructor with default values
    Paddle(float x = 0.0f, float y = 0.0f, float width = 10.0f, float height = 50.0f);
    
    // Destructor
    ~Paddle() = default;
    
    // Move the paddle based on its velocity
    void move();
    
    // Getters for paddle position
    float getX() const;
    float getY() const;
    
    // Getters for paddle dimensions
    float getWidth() const;
    float getHeight() const;
    
    // Setters for paddle position
    void setX(float x);
    void setY(float y);
    
    // Setters for paddle dimensions
    void setWidth(float width);
    void setHeight(float height);

private:
    float x_;      // X coordinate of the paddle
    float y_;      // Y coordinate of the paddle
    float width_;  // Width of the paddle
    float height_; // Height of the paddle
};

#endif // PADDLE_H