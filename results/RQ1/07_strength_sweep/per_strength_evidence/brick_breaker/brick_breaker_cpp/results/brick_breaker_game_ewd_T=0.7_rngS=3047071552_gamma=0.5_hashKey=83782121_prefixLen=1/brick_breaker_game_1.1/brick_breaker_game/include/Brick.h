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
    Brick(float x = 0.0f, float y = 0.0f, float width = 80.0f, float height = 30.0f);
    
    void destroy();
    bool isDestroyed() const;
    
    // Getters
    float getX() const;
    float getY() const;
    float getWidth() const;
    float getHeight() const;
    
    // Setters
    void setPosition(float x, float y);
    void setSize(float width, float height);
};

#endif // BRICK_H