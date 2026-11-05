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
    Brick(float x = 0.0f, float y = 0.0f, float width = 20.0f, float height = 10.0f);
    
    void destroy();
    bool isDestroyed() const;
    
    float getX() const;
    float getY() const;
    float getWidth() const;
    float getHeight() const;
    void setX(float x);
    void setY(float y);
};

#endif // BRICK_H