#ifndef BRICK_H
#define BRICK_H

/// @brief Brick class represents a breakable brick in the game
class Brick {
private:
    int x_;         ///< X coordinate of the brick
    int y_;         ///< Y coordinate of the brick
    int width_;     ///< Width of the brick
    int height_;    ///< Height of the brick
    bool alive_;    ///< Whether the brick is still alive (not destroyed)

public:
    /// @brief Construct a new Brick object
    /// @param x Initial x coordinate
    /// @param y Initial y coordinate
    /// @param width Width of the brick
    /// @param height Height of the brick
    Brick(int x = 0, int y = 0, int width = 50, int height = 20);

    /// @brief Destroy the brick
    void destroy();

    /// @brief Check if the brick is still alive
    /// @return True if the brick is alive, false otherwise
    bool isAlive() const;

    /// @brief Get the current x coordinate
    /// @return X coordinate
    int getX() const;

    /// @brief Get the current y coordinate
    /// @return Y coordinate
    int getY() const;

    /// @brief Get the width of the brick
    /// @return Width
    int getWidth() const;

    /// @brief Get the height of the brick
    /// @return Height
    int getHeight() const;
};

#endif // BRICK_H