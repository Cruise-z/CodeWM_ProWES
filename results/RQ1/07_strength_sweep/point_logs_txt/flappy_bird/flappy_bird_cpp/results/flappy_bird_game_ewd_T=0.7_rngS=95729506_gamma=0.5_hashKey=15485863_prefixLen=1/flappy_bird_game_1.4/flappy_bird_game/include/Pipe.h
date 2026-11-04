#ifndef PIPE_H
#define PIPE_H

class Pipe {
public:
    Pipe(float x, float y);
    ~Pipe();
    
    void move();
    void generate(float x, float y);
    float getX() const;
    float getY() const;
    
private:
    float x_;
    float y_;
    float width_;
    float height_;
};

#endif // PIPE_H