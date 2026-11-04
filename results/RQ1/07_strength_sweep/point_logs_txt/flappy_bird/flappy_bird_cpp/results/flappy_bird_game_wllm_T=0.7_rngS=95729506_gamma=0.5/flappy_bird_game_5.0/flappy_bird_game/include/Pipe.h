#ifndef PIPE_H
#define PIPE_H

class Pipe {
public:
    Pipe();
    ~Pipe();
    
    void move();
    void generate();
    int GetX() const;
    int GetTopHeight() const;
    int GetBottomHeight() const;
    
private:
    int x_;
    int top_height_;
    int bottom_height_;
};

#endif // PIPE_H