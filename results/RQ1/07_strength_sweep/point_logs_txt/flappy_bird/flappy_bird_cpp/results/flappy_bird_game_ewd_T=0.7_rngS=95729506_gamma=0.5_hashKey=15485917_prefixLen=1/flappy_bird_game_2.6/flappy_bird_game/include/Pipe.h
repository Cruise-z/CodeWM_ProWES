#ifndef PIPE_H
#define PIPE_H

class Pipe {
private:
    double x_position;
    double top_height;
    double bottom_height;
    bool passed;

public:
    Pipe();
    ~Pipe() = default;
    
    void move();
    void generate(double window_width);
    bool is_off_screen() const;
    bool get_passed() const;
    void set_passed(bool value);
    double get_x_position() const;
    double get_top_height() const;
    double get_bottom_height() const;
};

#endif // PIPE_H