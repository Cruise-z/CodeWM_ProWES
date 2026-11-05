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
    Brick();
    ~Brick() = default;
    
    void destroy();
    bool isAlive() const;
    
    void setPosition(int x, int y);
    void setSize(int width, int height);
    
    int getPositionX() const;
    int getPositionY() const;
    int getWidth() const;
    int getHeight() const;
};

#endif // BRICK_H