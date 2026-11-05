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
    static bool detectRectangles(int x1, int y1, int width1, int height1,
                                int x2, int y2, int width2, int height2);
};

#endif // COLLISION_H