#ifndef PIPE_H
#define PIPE_H

class Pipe {
private:
    float x_;
    float y_;
    float width_;
    float gap_;
    static constexpr float kSpeed_ = 3.0f;

public:
    Pipe(float x, float y);
    ~Pipe() = default;
    
    void move();
    void generate(float x, float y);
    float GetX() const;
    float GetY() const;
    float GetWidth() const;
    float GetGap() const;
};

#endif // PIPE_H