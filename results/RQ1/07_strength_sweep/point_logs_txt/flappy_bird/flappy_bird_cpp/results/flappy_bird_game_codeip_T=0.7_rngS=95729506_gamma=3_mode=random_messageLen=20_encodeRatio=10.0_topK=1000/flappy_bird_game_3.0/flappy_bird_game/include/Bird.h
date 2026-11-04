#ifndef BIRD_H
#define BIRD_H

class Bird {
public:
    Bird();
    void flap();
    void fall();
    // Assuming we need a way to track position for testing purposes
    // This is a simple implementation that could be expanded
    double getPosition() const;
    
private:
    double position_;
    double velocity_;
};

#endif // BIRD_H