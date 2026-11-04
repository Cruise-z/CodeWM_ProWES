#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Brick entity class
 * 
 * This class represents a brick in the game, handling its position
 * and state (destroyed or not).
 */
class Brick {
private:
    int x_;          ///< X coordinate of the brick's position
    int y_;          ///< Y coordinate of the brick's position
    int width_;      ///< Width of the brick
    int height_;     ///< Height of the brick
    bool destroyed_; ///< Flag indicating if the brick has been destroyed

public:
    /**
     * @brief Construct a new Brick object
     * 
     * Initializes the brick at the specified position with default dimensions
     * and sets it as not destroyed
     * 
     * @param x X coordinate of the brick's position
     * @param y Y coordinate of the brick's position
     */
    Brick(int x, int y);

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
     * @brief Check if the brick has been destroyed
     * 
     * @return true if the brick is destroyed
     * @return false if the brick is intact
     */
    bool isDestroyed() const;

    /**
     * @brief Destroy the brick
     * 
     * Sets the destroyed flag to true
     */
    void destroy();

    /**
     * @brief Set the position of the brick
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(int x, int y);
};

#endif // BRICK_H