#ifndef PADDLE_H
#define PADDLE_H

/// @brief Paddle class represents the player-controlled paddle entity
class Paddle {
private:
    int x_;         ///< X coordinate of the paddle
    int y_;         ///< Y coordinate of the paddle
    int width_;     ///< Width of the paddle
    int height_;    ///< Height of the paddle

public:
    /// @brief Construct a new Paddle object
    /// @param x Initial X coordinate
    /// @param y Initial Y coordinate
    /// @param width Width of the paddle
    /// @param height Height of the paddle
    Paddle(int x, int y, int width, int height);

    /// @brief Move the paddle to the right
    void moveRight();

    /// @brief Move the paddle to the left
    void moveLeft();

    /// @brief Get the current X coordinate
    /// @return X coordinate
    int getX() const;

    /// @brief Get the current Y coordinate
    /// @return Y coordinate
    int getY() const;

    /// @brief Get the width of the paddle
    /// @return Width
    int getWidth() const;

    /// @brief Get the height of the paddle
    /// @return Height
    int getHeight() const;
};

#endif // PADDLE_H