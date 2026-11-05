#ifndef PIPE_H
#define PIPE_H

class Pipe {
public:
    Pipe(int x, int y);
    ~Pipe();
    
    void move();
    void generate(int x, int y);
    int GetX() const;
    int GetY() const;
    
private:
    int x_;
    int y_;
    static constexpr int kSpeed = 1;
};

#endif // PIPE_H