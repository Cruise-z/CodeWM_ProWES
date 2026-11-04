#ifndef PIPE_H
#define PIPE_H

class Pipe {
public:
    Pipe();
    ~Pipe();
    
    void move();
    void generate();
    
    // Getters for testing purposes
    double getX() const;
    double getYTop() const;
    double getYBottom() const;
    bool getPassed() const;

private:
    double x_;
    double y_top_;
    double y_bottom_;
    bool passed_;
};

#endif // PIPE_H