#ifndef BALL_H
#define BALL_H

/// @brief Ball class represents the game ball entity
class Ball {
private:
    int x_;         ///< X coordinate of the ball
    int y_;         ///< Y coordinate of the ball
    int dx_;        ///< X velocity of the ball
    int dy_;        ///< Y velocity of the ball

public:
    /// @brief Construct a new Ball object
    /// @param x Initial x coordinate
    /// @param y Initial y coordinate
    /// @param dx Initial x velocity
    /// @param dy Initial y velocity
    Ball(int x = 0, int y = 0, int dx = 5, int dy = 5);

    /// @brief Move the ball according to its velocity
    void move();

    /// @brief Get the current x coordinate
    /// @return X coordinate
    int getX() const;

    /// @brief Get the current y coordinate
    /// @return Y coordinate
    int getY() const;
};

#endif // BALL_H