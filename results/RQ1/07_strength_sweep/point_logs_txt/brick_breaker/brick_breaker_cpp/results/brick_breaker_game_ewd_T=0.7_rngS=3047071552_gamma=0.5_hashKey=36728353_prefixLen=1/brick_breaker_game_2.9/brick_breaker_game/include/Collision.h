#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

class Collision {
public:
    /**
     * Detects collision between ball and paddle
     * @param ball The ball object
     * @param paddle The paddle object
     * @return true if collision occurs, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * Detects collision between ball and brick
     * @param ball The ball object
     * @param brick The brick object
     * @return true if collision occurs, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * Detects collision between two objects (generic version)
     * @param x1 X coordinate of first object
     * @param y1 Y coordinate of first object
     * @param width1 Width of first object
     * @param height1 Height of first object
     * @param x2 X coordinate of second object
     * @param y2 Y coordinate of second object
     * @param width2 Width of second object
     * @param height2 Height of second object
     * @return true if collision occurs, false otherwise
     */
    bool detect(float x1, float y1, float width1, float height1,
                float x2, float y2, float width2, float height2) const;
};

#endif // COLLISION_H