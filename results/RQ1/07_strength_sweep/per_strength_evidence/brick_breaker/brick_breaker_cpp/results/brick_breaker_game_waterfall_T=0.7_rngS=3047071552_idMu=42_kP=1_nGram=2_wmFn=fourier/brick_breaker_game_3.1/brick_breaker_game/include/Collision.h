#ifndef COLLISION_H
#define COLLISION_H

#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

class Collision {
public:
    /**
     * Detects collision between ball and paddle
     * @param ball The ball object
     * @param paddle The paddle object
     * @return true if collision detected, false otherwise
     */
    static bool detect(const Ball& ball, const Paddle& paddle);
    
    /**
     * Detects collision between ball and brick
     * @param ball The ball object
     * @param brick The brick object
     * @return true if collision detected, false otherwise
     */
    static bool detect(const Ball& ball, const Brick& brick);
};

#endif // COLLISION_H