#ifndef PIPE_H
#define PIPE_H

class Pipe {
public:
    Pipe(float x, float height);
    ~Pipe();
    
    void move();
    void generate(float x, float height);
    float GetX() const;
    float GetHeight() const;

private:
    float x_;
    float height_;
    static constexpr float kSpeed = 3.0f;
};

#endif // PIPE_H