#ifndef PIPE_H
#define PIPE_H

class Pipe {
private:
    float x_;
    float y_;
    float width_;
    float gap_;
    float speed_;

public:
    Pipe(float x = 400.0f, float y = 0.0f, float width = 50.0f, float gap = 150.0f, float speed = 2.0f);
    
    void move();
    void generate(float x, float y);
    float getX() const;
    float getY() const;
    float getWidth() const;
    float getGap() const;
    float getSpeed() const;
};

#endif // PIPE_H