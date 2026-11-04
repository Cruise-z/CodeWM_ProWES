#ifndef PIPE_H
#define PIPE_H

class Pipe {
public:
    Pipe();
    void move();
    void generate();
    bool is_off_screen() const;
    float get_x() const;
    float get_top_height() const;
    float get_bottom_height() const;

private:
    float x_;
    float top_height_;
    float bottom_height_;
    static constexpr float SPEED_ = 3.0f;
    static constexpr float GAP_ = 150.0f;
    static constexpr float PIPE_WIDTH_ = 80.0f;
};

#endif // PIPE_H