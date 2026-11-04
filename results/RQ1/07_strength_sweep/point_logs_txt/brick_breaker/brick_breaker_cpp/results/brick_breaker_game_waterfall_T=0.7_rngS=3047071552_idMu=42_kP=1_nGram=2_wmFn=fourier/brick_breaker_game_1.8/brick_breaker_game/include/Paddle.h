#ifndef PADDLE_H
#define PADDLE_H

/// @brief Paddle class represents the game paddle entity
class Paddle {
private:
    int x_;         ///< X coordinate of the paddle
    int y_;         ///< Y coordinate of the paddle
    int width_;     ///< Width of the paddle
    int height_;    ///< Height of the paddle

public:
    /// @brief Construct a new Paddle object
    /// @param x Initial x coordinate
    /// @param y Initial y coordinate
    /// @param width Width of the paddle
    /// @param height Height of the paddle
    Paddle(int x = 0, int y = 0, int width = 100, int height = 20);

    /// @brief Move the paddle to the right
    void moveRight();

    /// @brief Move the paddle to the left
    void moveLeft();

    /// @brief Get the current x coordinate
    /// @return X coordinate
    int getX() const;

    /// @brief Get the current y coordinate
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