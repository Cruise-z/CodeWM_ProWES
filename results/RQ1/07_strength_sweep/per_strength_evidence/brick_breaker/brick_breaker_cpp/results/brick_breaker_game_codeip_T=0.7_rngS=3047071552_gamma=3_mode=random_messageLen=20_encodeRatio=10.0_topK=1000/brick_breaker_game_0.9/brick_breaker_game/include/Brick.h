#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the game
 * 
 * The Brick class handles the brick's position, state, and related properties.
 * A brick can be destroyed when hit by the ball.
 */
class Brick {
private:
    int x_;      ///< X coordinate of the brick's position
    int y_;      ///< Y coordinate of the brick's position
    int width_;  ///< Width of the brick
    int height_; ///< Height of the brick
    bool destroyed_; ///< State indicating if the brick is destroyed

public:
    /**
     * @brief Construct a new Brick object
     * 
     * Initializes the brick at a specified position with default dimensions.
     * 
     * @param x X coordinate of the brick's position
     * @param y Y coordinate of the brick's position
     */
    Brick(int x = 0, int y = 0);

    /**
     * @brief Get the current X position of the brick
     * 
     * @return int The X coordinate
     */
    int getPositionX() const;

    /**
     * @brief Get the current Y position of the brick
     * 
     * @return int The Y coordinate
     */
    int getPositionY() const;

    /**
     * @brief Set the position of the brick
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(int x, int y);

    /**
     * @brief Get the width of the brick
     * 
     * @return int The width
     */
    int getWidth() const;

    /**
     * @brief Get the height of the brick
     * 
     * @return int The height
     */
    int getHeight() const;

    /**
     * @brief Check if the brick is destroyed
     * 
     * @return true if the brick is destroyed
     * @return false if the brick is active
     */
    bool isDestroyed() const;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick cannot be revived.
     */
    void destroy();
};

#endif // BRICK_H