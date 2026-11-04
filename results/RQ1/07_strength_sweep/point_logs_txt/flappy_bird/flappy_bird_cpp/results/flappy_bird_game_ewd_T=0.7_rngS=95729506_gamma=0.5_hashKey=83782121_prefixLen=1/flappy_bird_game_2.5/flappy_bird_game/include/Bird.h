#ifndef BIRD_H
#define BIRD_H

class Bird {
public:
    Bird();
    ~Bird();
    
    void flap();
    void fall();
    double getPosition() const;
    
private:
    double position_;
    double velocity_;
};

#endif // BIRD_H