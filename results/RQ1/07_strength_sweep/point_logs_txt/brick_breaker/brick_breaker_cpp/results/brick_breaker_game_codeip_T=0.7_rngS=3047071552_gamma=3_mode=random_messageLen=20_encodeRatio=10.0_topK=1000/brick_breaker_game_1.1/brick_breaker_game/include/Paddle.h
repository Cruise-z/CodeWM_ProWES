#ifndef PADDLE_H
#define PADDLE_H

#include <utility>

class Paddle {
private:
    std::pair<int, int> position_;
    int width_;
    int height_;

public:
    Paddle();
    ~Paddle() = default;
    
    void moveLeft();
    void moveRight();
    void setPosition(int x, int y);
    std::pair<int, int> getPosition() const;
    int getWidth() const;
    int getHeight() const;
};

#endif // PADDLE_H