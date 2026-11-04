#ifndef PIPE_H
#define PIPE_H

/**
 * @brief Pipe class represents a pipe obstacle in the game
 * 
 * This class encapsulates the behavior and state of a pipe obstacle,
 * including its position, size, and passing status.
 */
class Pipe {
public:
    /**
     * @brief Construct a new Pipe object
     * 
     * Initializes the pipe with default starting position and properties.
     */
    Pipe();

    /**
     * @brief Move the pipe horizontally to the left
     * 
     * Updates the pipe's x position to simulate movement across the screen.
     */
    void move();

    /**
     * @brief Generate a new pipe at the right edge of the screen
     * 
     * Resets the pipe's position to the right edge and sets it to an unpassed state.
     */
    void generate();

    /**
     * @brief Check if the pipe has been passed by the bird
     * 
     * @return true If the pipe has been passed
     * @return false If the pipe has not been passed
     */
    bool getPassed() const;

    /**
     * @brief Mark the pipe as passed
     * 
     * Sets the pipe's passed flag to true, indicating the bird has successfully flown past it.
     */
    void setPassed();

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
     * @brief Check if the pipe is off-screen (moved completely to the left)
     * 
     * @return true If the pipe is off-screen
     * @return false If the pipe is still visible
     */
    bool isOffScreen() const;

private:
    static constexpr float SPEED = 3.0f;         ///< Speed at which the pipe moves
    static constexpr float WIDTH = 80.0f;        ///< Width of the pipe
    static constexpr float GAP = 200.0f;         ///< Vertical gap between top and bottom pipes
    static constexpr float SCREEN_WIDTH = 800.0f; ///< Width of the game screen
    
    float x_position_;   ///< Current horizontal position
    float top_height_;   ///< Height of the top pipe segment
    float bottom_y_;     ///< Y position of the bottom pipe segment
    float bottom_height_;///< Height of the bottom pipe segment
    bool passed_;        ///< Flag indicating whether the bird has passed this pipe
};

#endif // PIPE_H