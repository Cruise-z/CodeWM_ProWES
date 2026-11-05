#ifndef PIPE_H
#define PIPE_H

class Pipe {
private:
    double x_;           // X position of the pipe
    double y_;           // Y position of the pipe (top pipe's top edge)
    double gap_;         // Vertical gap between top and bottom pipes
    double width_;       // Width of the pipe
    double speed_;       // Speed at which the pipe moves

public:
    // Constructor with default values
    Pipe(double x = 300.0, double y = 0.0, double gap = 150.0, 
         double width = 50.0, double speed = 3.0);
    
    ~Pipe() = default;
    
    // Move the pipe leftward
    void move();
    
    // Generate a new pipe at a given x position with random y position
    void generate(double x);
    
    // Getters
    double getX() const;
    double getY() const;
    double getGap() const;
    double getWidth() const;
    double getSpeed() const;
    
    // Check if the pipe has moved off-screen (left side)
    bool isOffScreen() const;
    
    // Check if bird passed through the pipe (for scoring)
    bool isPassed(double bird_x) const;
};

#endif // PIPE_H