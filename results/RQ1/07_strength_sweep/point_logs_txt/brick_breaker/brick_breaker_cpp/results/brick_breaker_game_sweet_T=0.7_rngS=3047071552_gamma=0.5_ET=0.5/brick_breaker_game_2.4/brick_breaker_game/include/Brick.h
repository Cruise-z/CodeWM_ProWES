#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the game
 * 
 * This class encapsulates the brick's properties and behavior,
 * including its position, state (alive/dead), and rendering.
 */
class Brick {
private:
    int x_;          ///< X coordinate of the brick's position
    int y_;          ///< Y coordinate of the brick's position
    int width_;      ///< Width of the brick
    int height_;     ///< Height of the brick
    bool alive_;     ///< Whether the brick is currently alive (visible)

public:
    /**
     * @brief Construct a new Brick object with default parameters
     * 
     * Creates a brick with default position at (0, 0), 
     * dimensions of 60x20, and sets it as alive.
     */
    Brick();

    /**
     * @brief Construct a new Brick object with specified parameters
     * 
     * @param x Initial X position
     * @param y Initial Y position
     * @param width Brick width
     * @param height Brick height
     */
    Brick(int x, int y, int width, int height);

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed (not alive). This method
     * should be called when the brick is hit by the ball.
     */
    void destroy();

    /**
     * @brief Get the current X position of the brick
     * 
     * @return int X coordinate
     */
    int getX() const;

    /**
     * @brief Get the current Y position of the brick
     * 
     * @return int Y coordinate
     */
    int getY() const;

    /**
     * @brief Get the width of the brick
     * 
     * @return int Width
     */
    int getWidth() const;

    /**
     * @brief Get the height of the brick
     * 
     * @return int Height
     */
    int getHeight() const;

    /**
     * @brief Check if the brick is currently alive
     * 
     * @return true if the brick is alive (visible)
     * @return false if the brick is destroyed (not visible)
     */
    bool isAlive() const;

    /**
     * @brief Set the brick's position
     * 
     * @param x New X position
     * @param y New Y position
     */
    void setPosition(int x, int y);
};

#endif // BRICK_H