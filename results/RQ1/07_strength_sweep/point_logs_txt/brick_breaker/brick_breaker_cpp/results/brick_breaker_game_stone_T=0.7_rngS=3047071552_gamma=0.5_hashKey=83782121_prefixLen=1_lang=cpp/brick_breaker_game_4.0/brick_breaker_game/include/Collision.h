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
    
    // Detect collision between two rectangles
    static bool detect(const int x1, const int y1, const int width1, const int height1,
                       const int x2, const int y2, const int width2, const int height2);
};

#endif // COLLISION_H