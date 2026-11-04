#ifndef PIPE_H
#define PIPE_H

class Pipe {
public:
    Pipe();
    ~Pipe();
    
    void move();
    void generate();
    
private:
    double x_position_;
    double y_position_;
    double width_;
    double height_;
};

#endif // PIPE_H