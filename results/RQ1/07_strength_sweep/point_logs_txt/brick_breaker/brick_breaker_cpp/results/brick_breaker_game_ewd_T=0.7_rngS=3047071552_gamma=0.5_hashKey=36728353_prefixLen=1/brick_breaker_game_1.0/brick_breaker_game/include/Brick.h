#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the game
 * 
 * The Brick class handles the brick's position, state,
 * and related properties within the game.
 */
class Brick {
private:
    int x_position;    ///< Current X coordinate of the brick
    int y_position;    ///< Current Y coordinate of the brick
    int width;         ///< Width of the brick
    int height;        ///< Height of the brick
    bool destroyed;    ///< Whether the brick has been destroyed

public:
    /**
     * @brief Construct a new Brick object with default values
     */
    Brick();

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick
     * should no longer be rendered or participate in collisions.
     */
    void destroy();

    /**
     * @brief Check if the brick is destroyed
     * 
     * @return true if the brick has been destroyed
     * @return false if the brick is still intact
     */
    bool isDestroyed() const;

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
};

#endif // BRICK_H