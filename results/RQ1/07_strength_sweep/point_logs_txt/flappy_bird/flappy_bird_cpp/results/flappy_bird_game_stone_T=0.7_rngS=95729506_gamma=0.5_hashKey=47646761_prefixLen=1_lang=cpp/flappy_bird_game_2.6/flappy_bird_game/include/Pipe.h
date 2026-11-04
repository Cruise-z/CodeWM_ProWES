#ifndef PIPE_H
#define PIPE_H

class Pipe {
public:
    Pipe();
    ~Pipe();
    
    void move();
    void generate();
    
private:
    double x_;
    double top_height_;
    double bottom_height_;
    bool passed_;
};

#endif // PIPE_H