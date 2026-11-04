#ifndef PIPE_H
#define PIPE_H

class Pipe {
private:
    int x_position_;
    int y_position_;
    static constexpr int kDefaultXPosition = 100;
    static constexpr int kDefaultYPosition = 0;

public:
    Pipe();
    void move();
    void generate();
    int get_x_position() const;
    int get_y_position() const;
};

#endif // PIPE_H