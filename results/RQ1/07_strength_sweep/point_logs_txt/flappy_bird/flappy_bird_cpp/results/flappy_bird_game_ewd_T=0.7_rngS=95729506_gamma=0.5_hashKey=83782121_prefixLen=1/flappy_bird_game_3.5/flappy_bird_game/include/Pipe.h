#ifndef PIPE_H
#define PIPE_H

class Pipe {
public:
    Pipe();
    ~Pipe();
    
    void move();
    void generate();
    int getXPosition() const;
    int getTopHeight() const;
    int getBottomHeight() const;
    
private:
    int x_position_;
    int top_height_;
    int bottom_height_;
    static constexpr int kPipeWidth = 50;
    static constexpr int kPipeSpeed = 3;
    static constexpr int kGapSize = 150;
    static constexpr int kMinPipeHeight = 50;
    static constexpr int kMaxPipeHeight = 300;
};

#endif // PIPE_H