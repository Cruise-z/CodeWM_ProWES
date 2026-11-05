#ifndef BIRD_H
#define BIRD_H

class Bird {
public:
    Bird();
    ~Bird();
    
    void flap();
    void fall();
    int getPosition() const;
    
private:
    int position_;
    static constexpr int kGravity_ = 1;
    static constexpr int kFlapStrength_ = -5;
};

#endif // BIRD_H