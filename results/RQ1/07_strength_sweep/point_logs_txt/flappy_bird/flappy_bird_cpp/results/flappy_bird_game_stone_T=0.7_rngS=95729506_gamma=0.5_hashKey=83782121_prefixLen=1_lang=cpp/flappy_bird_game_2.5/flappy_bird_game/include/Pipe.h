#ifndef PIPE_H
#define PIPE_H

class Pipe {
private:
    float x_;
    float y_top_;
    float y_bottom_;
    float width_;
    float gap_;
    float speed_;

public:
    Pipe(float x, float y_top, float gap);
    ~Pipe() = default;
    
    void move();
    void generate(float x, float y_top, float gap);
    float getX() const;
    float getYTop() const;
    float getYBottom() const;
    float getWidth() const;
    float getGap() const;
    float getSpeed() const;
};

#endif // PIPE_H