#ifndef BRICK_H
#define BRICK_H

class Brick {
private:
    float x_;
    float y_;
    float width_;
    float height_;
    bool destroyed_;

public:
    // Constructor with default values
    explicit Brick(float x = 0.0f, float y = 0.0f, float width = 60.0f, float height = 20.0f);
    
    // Destructor
    ~Brick() = default;
    
    // Getters
    float getX() const;
    float getY() const;
    float getWidth() const;
    float getHeight() const;
    bool isDestroyed() const;
    
    // Setters
    void setPosition(float x, float y);
    void setSize(float width, float height);
    
    // Brick destruction logic
    void destroy();
};

#endif // BRICK_H