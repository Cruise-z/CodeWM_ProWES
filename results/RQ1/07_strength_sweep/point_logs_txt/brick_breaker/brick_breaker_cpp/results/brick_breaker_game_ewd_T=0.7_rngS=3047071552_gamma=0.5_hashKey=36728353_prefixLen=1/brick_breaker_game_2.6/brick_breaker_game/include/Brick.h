#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the Pong game
 * 
 * The Brick class handles the brick's position, state, and related properties
 * in the Pong game. It can be destroyed when hit by the ball.
 */
class Brick {
private:
    int x_;       ///< X coordinate of the brick's position
    int y_;       ///< Y coordinate of the brick's position
    bool destroyed_; ///< State indicating if the brick is destroyed

public:
    /**
     * @brief Construct a new Brick object with default position and state
     * 
     * Initializes the brick at position (0, 0) and sets it as not destroyed
     */
    Brick();

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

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
     * @param x The new X coordinate
     * @param y The new Y coordinate
     */
    void setPosition(int x, int y);

    /**
     * @brief Check if the brick is destroyed
     * 
     * @return true if the brick is destroyed
     * @return false if the brick is intact
     */
    bool isDestroyed() const;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. This method should be called when the brick
     * is hit by the ball.
     */
    void destroy();
};

#endif // BRICK_H