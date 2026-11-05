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
    void move();
    float getX() const;
    float getY() const;
    float getWidth() const;
    float getGap() const;
    bool isOffScreen() const;
    void reset(float new_x);
};

#endif // PIPE_H