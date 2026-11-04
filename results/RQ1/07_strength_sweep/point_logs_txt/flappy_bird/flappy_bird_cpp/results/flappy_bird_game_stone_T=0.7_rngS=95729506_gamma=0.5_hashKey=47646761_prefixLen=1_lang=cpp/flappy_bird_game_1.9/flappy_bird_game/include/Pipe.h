#ifndef PIPE_H
#define PIPE_H

class Pipe {
private:
    int x_position_;
    int y_position_;
    static constexpr int PIPE_WIDTH = 50;
    static constexpr int PIPE_GAP = 150;

public:
    Pipe();
    void move();
    void generate();
    int get_x_position() const;
    int get_y_position() const;
    static constexpr int get_width() { return PIPE_WIDTH; }
    static constexpr int get_gap() { return PIPE_GAP; }
};

#endif // PIPE_H