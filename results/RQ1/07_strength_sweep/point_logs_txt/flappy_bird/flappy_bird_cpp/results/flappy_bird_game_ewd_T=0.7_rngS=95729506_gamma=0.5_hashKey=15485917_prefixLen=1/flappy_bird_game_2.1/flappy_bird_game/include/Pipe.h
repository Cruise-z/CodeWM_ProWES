#ifndef PIPE_H
#define PIPE_H

class Pipe {
public:
    Pipe(float x, float y, float gap);
    ~Pipe();
    
    void move();
    void generate(float x, float y, float gap);
    float getX() const;
    float getY() const;
    float getGap() const;
    
private:
    float x_;
    float y_;
    float gap_;
    static constexpr float kSpeed_ = 3.0f;
};

#endif // PIPE_H