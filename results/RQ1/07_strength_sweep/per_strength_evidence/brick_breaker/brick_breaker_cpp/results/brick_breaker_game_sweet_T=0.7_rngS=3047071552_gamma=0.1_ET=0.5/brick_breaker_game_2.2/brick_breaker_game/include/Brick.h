#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the Pong game
 * 
 * This class manages the brick's state including whether it's destroyed
 * and its position within the game environment.
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object with default position
     * 
     * Initializes the brick at position (0, 0) and sets it as not destroyed
     */
    Brick();

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Check if the brick is destroyed
     * 
     * @return true if the brick has been destroyed
     * @return false if the brick is still intact
     */
    bool isDestroyed() const;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick cannot be revived.
     */
    void destroy();

    /**
     * @brief Set the brick's position
     * 
     * @param x New x-coordinate position
     * @param y New y-coordinate position
     */
    void setPosition(int x, int y);

    /**
     * @brief Get the brick's current x-position
     * 
     * @return int Current x-coordinate
     */
    int getX() const;

    /**
     * @brief Get the brick's current y-position
     * 
     * @return int Current y-coordinate
     */
    int getY() const;

    /**
     * @brief Get the brick's width
     * 
     * @return int Width of the brick
     */
    int getWidth() const;

    /**
     * @brief Get the brick's height
     * 
     * @return int Height of the brick
     */
    int getHeight() const;

private:
    // Brick position
    int x_;
    int y_;
    
    // Brick state
    bool is_destroyed_;
    
    // Brick dimensions
    static const int kWidth = 40;
    static const int kHeight = 20;
};

#endif // BRICK_H