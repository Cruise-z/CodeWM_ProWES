#ifndef BRICK_H
#define BRICK_H

class Brick {
private:
    float x_;
    float y_;
    float width_;
    float height_;
    bool alive_;

public:
    Brick();
    ~Brick() = default;
    
    void destroy();
    bool isAlive() const;
    void setPosition(float x, float y);
    void setSize(float width, float height);
    float getX() const;
    float getY() const;
    float getWidth() const;
    float getHeight() const;
};

#endif // BRICK_H