#ifndef PIPE_H
#define PIPE_H

class Pipe {
private:
    int position_;

public:
    Pipe();
    void move();
    void generate();
    int get_position() const;
};

#endif // PIPE_H