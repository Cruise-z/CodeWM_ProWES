#ifndef COLLISION_H
#define COLLISION_H

#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

class Collision {
public:
    Collision() = default;
    ~Collision() = default;
    
    // Detect collision between ball and paddle
    bool detect(const Ball& ball, const Paddle& paddle) const;
    
    // Detect collision between ball and brick
    bool detect(const Ball& ball, const Brick& brick) const;
    
    // Detect collision between two bricks
    bool detect(const Brick& brick1, const Brick& brick2) const;
};

#endif // COLLISION_H