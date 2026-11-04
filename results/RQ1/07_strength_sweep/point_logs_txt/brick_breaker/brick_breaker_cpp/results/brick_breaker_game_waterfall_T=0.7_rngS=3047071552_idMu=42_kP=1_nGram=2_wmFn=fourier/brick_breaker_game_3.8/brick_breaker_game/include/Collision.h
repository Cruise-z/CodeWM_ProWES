#ifndef COLLISION_H
#define COLLISION_H

#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

class Collision {
public:
    /**
     * Detects collision between ball and paddle
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object
     * @return True if collision detected, false otherwise
     */
    static bool detect_ball_paddle(const Ball& ball, const Paddle& paddle);
    
    /**
     * Detects collision between ball and brick
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return True if collision detected, false otherwise
     */
    static bool detect_ball_brick(const Ball& ball, const Brick& brick);
    
    /**
     * Detects collision between ball and walls (left/right/top/bottom)
     * @param ball Reference to the ball object
     * @param window_width Width of the game window
     * @param window_height Height of the game window
     * @return True if collision with wall detected, false otherwise
     */
    static bool detect_wall_collision(const Ball& ball, float window_width, float window_height);
};

#endif // COLLISION_H