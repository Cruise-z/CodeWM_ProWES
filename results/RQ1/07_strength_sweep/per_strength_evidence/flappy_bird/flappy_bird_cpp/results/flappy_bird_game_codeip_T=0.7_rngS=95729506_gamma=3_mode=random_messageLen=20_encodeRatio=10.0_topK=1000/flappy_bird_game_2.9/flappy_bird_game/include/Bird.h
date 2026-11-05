#ifndef BIRD_H
#define BIRD_H

class Bird {
public:
    Bird();
    ~Bird();
    
    void flap();
    void fall();
    
    // Getters for testing purposes
    double getVelocity() const;
    double getPosition() const;

private:
    double velocity_;
    double position_;
};

#endif // BIRD_H