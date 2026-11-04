#ifndef PIPE_H
#define PIPE_H

class Pipe {
private:
    float x_;
    float top_height_;
    float bottom_height_;
    static constexpr float SPEED_ = 3.0f;  // Pixels per frame
    static constexpr float WIDTH_ = 50.0f; // Pixels

public:
    Pipe(float x = 400.0f, float top_height = 0.0f, float bottom_height = 0.0f);
    
    void move();
    void generate(float window_height);
    bool isOffScreen() const;
    float getX() const;
    float getTopHeight() const;
    float getBottomHeight() const;
    float getWidth() const;
};

#endif // PIPE_H