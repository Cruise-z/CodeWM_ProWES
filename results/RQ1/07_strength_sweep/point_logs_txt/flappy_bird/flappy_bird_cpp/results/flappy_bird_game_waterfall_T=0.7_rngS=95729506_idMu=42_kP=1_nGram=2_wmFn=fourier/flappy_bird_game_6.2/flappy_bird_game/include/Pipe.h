#ifndef PIPE_H
#define PIPE_H

/**
 * @brief Pipe class represents a pipe obstacle in the Flappy Bird game
 * 
 * This class manages the pipe's position, size, and movement mechanics
 * including generation and horizontal movement.
 */
class Pipe {
public:
    /**
     * @brief Construct a new Pipe object
     * 
     * Initializes the pipe with default starting position and properties
     */
    Pipe();

    /**
     * @brief Move the pipe horizontally to the left
     * 
     * Updates the pipe's x position by moving it closer to the bird
     */
    void move();

    /**
     * @brief Generate a new pipe at the right edge of the screen
     * 
     * Resets the pipe's position to the far right and sets random height
     */
    void generate();

    /**
     * @brief Check if the pipe has been passed by the bird
     * 
     * @return true If the bird has passed this pipe
     * @return false If the bird has not yet passed this pipe
     */
    bool getPassed() const;

    /**
     * @brief Set the passed status of the pipe
     * 
     * @param passed The new passed status
     */
    void setPassed(bool passed);

    /**
     * @brief Get the current X position of the pipe
     * 
     * @return float The horizontal position of the pipe
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the top pipe
     * 
     * @return float The vertical position of the top pipe
     */
    float getTopY() const;

    /**
     * @brief Get the height of the top pipe
     * 
     * @return float The height of the top pipe
     */
    float getTopHeight() const;

    /**
     * @brief Get the height of the bottom pipe
     * 
     * @return float The height of the bottom pipe
     */
    float getBottomHeight() const;

    /**
     * @brief Check if the pipe is off-screen (moved completely past the left side)
     * 
     * @return true If the pipe is no longer visible on screen
     * @return false If the pipe is still visible on screen
     */
    bool isOffScreen() const;

private:
    static constexpr float SPEED = 3.0f;          ///< Horizontal movement speed
    static constexpr float WIDTH = 80.0f;        ///< Width of the pipe
    static constexpr float GAP = 200.0f;         ///< Vertical gap between top and bottom pipes
    static constexpr float SCREEN_WIDTH = 800.0f; ///< Width of the game screen
    
    float x_position;     ///< Current horizontal position
    float top_height;     ///< Height of the top pipe
    float bottom_height;  ///< Height of the bottom pipe
    bool passed;          ///< Whether the bird has passed this pipe
};

#endif // PIPE_H