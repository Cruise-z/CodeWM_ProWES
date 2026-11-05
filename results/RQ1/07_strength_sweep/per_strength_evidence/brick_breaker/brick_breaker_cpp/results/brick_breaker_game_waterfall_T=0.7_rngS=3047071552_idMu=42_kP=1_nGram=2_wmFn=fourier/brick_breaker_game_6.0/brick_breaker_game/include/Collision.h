#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

class Collision {
public:
    /**
     * Detects collision between ball and paddle
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object
     * @return True if collision detected, false otherwise
     */
    bool detect_ball_paddle(const Ball& ball, const Paddle& paddle) const;

    /**
     * Detects collision between ball and brick
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return True if collision detected, false otherwise
     */
    bool detect_ball_brick(const Ball& ball, const Brick& brick) const;

    /**
     * Detects collision between ball and walls (left/right/top/bottom)
     * @param ball Reference to the ball object
     * @param screen_width Width of the game screen
     * @param screen_height Height of the game screen
     * @return True if collision with wall detected, false otherwise
     */
    bool detect_wall_collision(const Ball& ball, float screen_width, float screen_height) const;
};

#endif // COLLISION_H