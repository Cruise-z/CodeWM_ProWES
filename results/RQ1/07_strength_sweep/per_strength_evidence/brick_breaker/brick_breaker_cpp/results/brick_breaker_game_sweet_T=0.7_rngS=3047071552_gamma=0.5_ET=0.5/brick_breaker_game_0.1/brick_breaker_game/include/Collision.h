#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

class Collision {
public:
    // Detect collision between ball and paddle
    static bool detect(const Ball& ball, const Paddle& paddle);
    
    // Detect collision between ball and brick
    static bool detect(const Ball& ball, const Brick& brick);
};

#endif // COLLISION_H