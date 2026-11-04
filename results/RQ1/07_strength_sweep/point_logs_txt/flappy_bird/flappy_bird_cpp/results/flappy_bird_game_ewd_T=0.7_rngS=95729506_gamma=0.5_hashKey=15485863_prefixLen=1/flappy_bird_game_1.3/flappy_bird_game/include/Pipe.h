#ifndef PIPE_H
#define PIPE_H

class Pipe {
private:
    float x_;
    float y_;
    float width_;
    float gap_;
    static constexpr float SPEED_ = 3.0f;

public:
    Pipe(float x = 800.0f, float y = 0.0f, float width = 80.0f, float gap = 200.0f);
    
    void move();
    void generate(float x, float y);
    
    float getX() const;
    float getY() const;
    float getWidth() const;
    float getGap() const;
    float getTopHeight() const;
    float getBottomHeight() const;
};

#endif // PIPE_H