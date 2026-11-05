#ifndef PIPE_H
#define PIPE_H

class Pipe {
private:
    float x_;
    float top_height_;
    float bottom_y_;
    float bottom_height_;

public:
    Pipe(float x = 400.0f, float top_height = 150.0f);
    
    void move();
    static Pipe generate(float screen_width);
    
    float getX() const;
    float getTopHeight() const;
    float getBottomY() const;
    float getBottomHeight() const;
};

#endif // PIPE_H