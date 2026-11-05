#ifndef PIPE_H
#define PIPE_H

class Pipe {
private:
    float x;
    float y;
    float width;
    float gap_height;
    float speed;

public:
    Pipe(float x_pos, float y_pos);
    ~Pipe() = default;
    
    void move();
    void generate();
    float getX() const;
    float getY() const;
    float getWidth() const;
    float getGapHeight() const;
    float getSpeed() const;
};

#endif // PIPE_H