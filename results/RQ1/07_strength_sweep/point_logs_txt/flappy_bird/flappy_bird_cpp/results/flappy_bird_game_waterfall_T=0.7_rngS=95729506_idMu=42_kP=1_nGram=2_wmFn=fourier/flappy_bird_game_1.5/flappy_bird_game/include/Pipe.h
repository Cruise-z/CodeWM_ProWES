#ifndef PIPE_H
#define PIPE_H

class Pipe {
private:
    float x_;
    float y_;
    float width_;
    float height_;

public:
    Pipe(float x = 500.0f, float height = 100.0f);
    
    void move();
    void generate(float x, float height);
    float getX() const;
    float getY() const;
    float getWidth() const;
    float getHeight() const;
};

#endif // PIPE_H