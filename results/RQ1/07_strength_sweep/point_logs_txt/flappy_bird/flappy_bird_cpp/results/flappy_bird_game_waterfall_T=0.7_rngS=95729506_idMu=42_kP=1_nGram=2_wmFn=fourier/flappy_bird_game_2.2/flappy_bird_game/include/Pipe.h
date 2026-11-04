#ifndef PIPE_H
#define PIPE_H

class Pipe {
private:
    float x_;
    float top_height_;
    float bottom_height_;

public:
    Pipe(float x, float top_height);
    static Pipe generate();
    void move();
    float getX() const;
    float getTopHeight() const;
    float getBottomHeight() const;
};

#endif // PIPE_H