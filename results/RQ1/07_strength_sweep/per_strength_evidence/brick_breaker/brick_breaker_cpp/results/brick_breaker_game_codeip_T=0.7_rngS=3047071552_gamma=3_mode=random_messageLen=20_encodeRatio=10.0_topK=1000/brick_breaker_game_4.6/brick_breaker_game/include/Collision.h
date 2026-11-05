#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

class Collision {
public:
    Collision() = default;
    ~Collision() = default;
    
    // Detect collision between ball and paddle
    bool detect(const Ball& ball, const Paddle& paddle) const;
    
    // Detect collision between ball and brick
    bool detect(const Ball& ball, const Brick& brick) const;
};

#endif // COLLISION_H