#ifndef PIPE_H
#define PIPE_H

class Pipe {
private:
    int x_position;
    int y_position;
    static const int PIPE_WIDTH = 50;
    static const int PIPE_GAP = 150;

public:
    Pipe();
    void move();
    void generate();
    int get_x_position() const;
    int get_y_position() const;
    static int get_width();
    static int get_gap();
};

#endif // PIPE_H