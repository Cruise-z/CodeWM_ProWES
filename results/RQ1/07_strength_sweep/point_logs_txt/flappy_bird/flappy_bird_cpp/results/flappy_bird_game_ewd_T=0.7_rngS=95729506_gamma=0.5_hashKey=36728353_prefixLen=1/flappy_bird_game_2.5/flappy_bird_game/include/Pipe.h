#ifndef PIPE_H
#define PIPE_H

class Pipe {
public:
    Pipe();
    ~Pipe();
    
    void move();
    void generate();
    
private:
    float x_position_;
    float y_position_;
    float width_;
    float height_;
    bool passed_;
};

#endif // PIPE_H