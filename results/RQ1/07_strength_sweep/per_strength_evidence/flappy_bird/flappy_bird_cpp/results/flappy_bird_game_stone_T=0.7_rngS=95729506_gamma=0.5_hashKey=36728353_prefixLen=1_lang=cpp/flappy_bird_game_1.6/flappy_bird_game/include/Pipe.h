#ifndef PIPE_H
#define PIPE_H

class Pipe {
public:
    Pipe();
    ~Pipe();
    
    void move();
    void generate();
    
    // Getters for pipe position and dimensions
    double getX() const;
    double getYTop() const;
    double getYBottom() const;
    double getWidth() const;
    double getGap() const;
    
    // Check if pipe has moved off screen
    bool isOffScreen() const;
    
    // Check if bird has passed through the pipe
    bool hasPassed(double birdX) const;

private:
    double x_;
    double y_top_;
    double y_bottom_;
    double width_;
    double gap_;
    double speed_;
    static constexpr double DEFAULT_SPEED = 3.0;
    static constexpr double DEFAULT_WIDTH = 80.0;
    static constexpr double DEFAULT_GAP = 150.0;
    static constexpr double SCREEN_WIDTH = 800.0;
};

#endif // PIPE_H