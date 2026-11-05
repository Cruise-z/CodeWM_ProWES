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
    bool alive_;     ///< Whether the brick is currently alive (visible) or destroyed

public:
    /**
     * @brief Construct a new Brick object with default parameters
     * 
     * Creates a brick with default position at (0, 0), 
     * dimensions of 60x20 units, and sets it as alive.
     */
    Brick();

    /**
     * @brief Construct a new Brick object with specified parameters
     * 
     * @param x Initial X position
     * @param y Initial Y position
     * @param width Width of the brick
     * @param height Height of the brick
     */
    Brick(int x, int y, int width, int height);

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed (not alive). This typically
     * happens when the ball collides with the brick.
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
     * @return int Width of the brick
     */
    int getWidth() const;

    /**
     * @brief Get the height of the brick
     * 
     * @return int Height of the brick
     */
    int getHeight() const;

    /**
     * @brief Check if the brick is currently alive
     * 
     * @return true if the brick is alive (visible)
     * @return false if the brick is destroyed
     */
    bool isAlive() const;

    /**
     * @brief Set the brick's position
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(int x, int y);
};

#endif // BRICK_H