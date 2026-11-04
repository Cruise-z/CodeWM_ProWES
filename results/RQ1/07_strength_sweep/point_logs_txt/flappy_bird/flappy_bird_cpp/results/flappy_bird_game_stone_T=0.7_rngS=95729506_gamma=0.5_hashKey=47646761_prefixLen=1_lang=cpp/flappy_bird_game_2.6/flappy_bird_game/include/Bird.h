#ifndef BIRD_H
#define BIRD_H

class Bird {
public:
    Bird();
    ~Bird();
    
    void flap();
    void fall();
    
private:
    double position_;
    double velocity_;
};

#endif // BIRD_H