#ifndef PIPE_H
#define PIPE_H

class Pipe {
private:
    float x_;
    float y_;
    float width_;
    float gap_;
    static constexpr float kSpeed_ = 2.0f;  // Default speed for pipe movement

public:
    Pipe(float x, float y, float width = 50.0f, float gap = 150.0f);
    ~Pipe() = default;
    
    void move();
    void generate(float x, float y);
    float getX() const;
    float getY() const;
    float getWidth() const;
    float getGap() const;
    bool isOffScreen() const;
};

#endif // PIPE_H