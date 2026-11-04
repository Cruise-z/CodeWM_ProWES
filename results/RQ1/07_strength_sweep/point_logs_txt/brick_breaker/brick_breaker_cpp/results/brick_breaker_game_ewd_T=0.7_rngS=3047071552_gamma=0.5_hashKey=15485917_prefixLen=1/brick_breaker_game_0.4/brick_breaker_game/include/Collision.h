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
     * @return true if collision occurs, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;
    
    /**
     * Detects collision between ball and brick
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return true if collision occurs, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;
    
    /**
     * Detects collision between ball and walls (left/right/top/bottom)
     * @param ball Reference to the ball object
     * @param window_width Width of the game window
     * @param window_height Height of the game window
     * @return true if collision with any wall occurs, false otherwise
     */
    bool detect_wall_collision(const Ball& ball, double window_width, double window_height) const;
};

#endif // COLLISION_H