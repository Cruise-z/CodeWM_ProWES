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
    static constexpr int kPipeWidth_ = 50;
    static constexpr int kPipeSpeed_ = 3;
    static constexpr int kGapSize_ = 150;
    static constexpr int kMinPipeHeight_ = 50;
    static constexpr int kMaxPipeHeight_ = 300;
};

#endif // PIPE_H