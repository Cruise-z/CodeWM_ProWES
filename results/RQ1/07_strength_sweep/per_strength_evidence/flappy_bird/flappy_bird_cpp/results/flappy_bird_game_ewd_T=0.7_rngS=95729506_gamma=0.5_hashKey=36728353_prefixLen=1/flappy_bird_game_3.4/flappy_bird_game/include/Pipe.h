#ifndef PIPE_H
#define PIPE_H

class Pipe {
public:
    Pipe();
    ~Pipe();
    
    void move();
    void generate();
    
    bool isActive() const;
    float getPositionX() const;
    float getTopHeight() const;
    float getBottomHeight() const;

private:
    float x_;
    float top_height_;
    float bottom_height_;
    bool active_;
};

#endif // PIPE_H