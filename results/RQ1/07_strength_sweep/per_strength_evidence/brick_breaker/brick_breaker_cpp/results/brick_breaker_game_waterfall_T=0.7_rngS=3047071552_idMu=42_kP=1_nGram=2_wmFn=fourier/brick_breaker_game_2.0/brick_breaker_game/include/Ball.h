#ifndef BALL_H
#define BALL_H

/// @brief Ball class represents the game ball entity
class Ball {
private:
    int x_;         ///< X coordinate of the ball
    int y_;         ///< Y coordinate of the ball
    int dx_;        ///< Change in X coordinate per move
    int dy_;        ///< Change in Y coordinate per move

public:
    /// @brief Construct a new Ball object
    /// @param x Initial X coordinate
    /// @param y Initial Y coordinate
    /// @param dx Horizontal speed
    /// @param dy Vertical speed
    Ball(int x, int y, int dx, int dy);

    /// @brief Move the ball according to its velocity
    void move();

    /// @brief Get the current X coordinate
    /// @return X coordinate
    int getX() const;

    /// @brief Get the current Y coordinate
    /// @return Y coordinate
    int getY() const;
};

#endif // BALL_H