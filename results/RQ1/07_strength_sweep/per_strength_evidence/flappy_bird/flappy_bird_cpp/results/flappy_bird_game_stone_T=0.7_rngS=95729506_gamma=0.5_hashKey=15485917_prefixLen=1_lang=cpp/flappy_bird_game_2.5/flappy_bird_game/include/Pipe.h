#ifndef PIPE_H
#define PIPE_H

class Pipe {
private:
    float x_;
    float y_;
    float gap_;
    float width_;
    float speed_;

public:
    Pipe(float x = 300.0f, float y = 0.0f, float gap = 150.0f);
    
    void move();
    void generate(float new_x);
    
    float getX() const;
    float getY() const;
    float getGap() const;
    float getWidth() const;
    float getSpeed() const;
};

#endif // PIPE_H