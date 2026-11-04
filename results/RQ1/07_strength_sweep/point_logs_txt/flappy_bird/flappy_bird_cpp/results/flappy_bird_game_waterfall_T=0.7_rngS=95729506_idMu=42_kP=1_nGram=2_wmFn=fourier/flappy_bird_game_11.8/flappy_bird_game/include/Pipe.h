#ifndef PIPE_H
#define PIPE_H

/**
 * @brief Pipe class represents a pipe obstacle in the game.
 * 
 * This class encapsulates the behavior and state of a pipe,
 * including its position, size, and movement mechanics.
 */
class Pipe {
public:
    /**
     * @brief Construct a new Pipe object.
     * 
     * Initializes the pipe with default starting position and dimensions.
     */
    Pipe();

    /**
     * @brief Destroy the Pipe object.
     */
    ~Pipe();

    /**
     * @brief Move the pipe horizontally.
     * 
     * This method updates the pipe's position to simulate movement
     * from right to left across the screen.
     */
    void move();

    /**
     * @brief Generate a new pipe at the specified position.
     * 
     * Creates a new pipe with randomized height (within game constraints)
     * at the given x-coordinate.
     * 
     * @param x_position The x-coordinate where the pipe should be generated
     */
    void generate(float x_position);

    /**
     * @brief Get the current X position of the pipe.
     * 
     * @return float The pipe's current horizontal position.
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the top pipe.
     * 
     * @return float The top pipe's current vertical position.
     */
    float getTopY() const;

    /**
     * @brief Get the height of the top pipe.
     * 
     * @return float The top pipe's height.
     */
    float getTopHeight() const;

    /**
     * @brief Get the Y position of the bottom pipe.
     * 
     * @return float The bottom pipe's current vertical position.
     */
    float getBottomY() const;

    /**
     * @brief Get the height of the bottom pipe.
     * 
     * @return float The bottom pipe's height.
     */
    float getBottomHeight() const;

    /**
     * @brief Check if the pipe has passed the left edge of the screen.
     * 
     * @return true If the pipe is off-screen to the left
     * @return false If the pipe is still visible on screen
     */
    bool isOffScreen() const;

    /**
     * @brief Check if the bird has passed the pipe (for scoring).
     * 
     * @param bird_x The bird's current X position
     * @return true If the bird has passed the pipe
     * @return false If the bird hasn't passed the pipe yet
     */
    bool hasBirdPassed(float bird_x) const;

private:
    static constexpr float SPEED = 3.0f;        ///< Speed at which pipes move leftward
    static constexpr float WIDTH = 80.0f;       ///< Width of the pipe
    static constexpr float GAP = 200.0f;        ///< Vertical gap between top and bottom pipes
    static constexpr float MIN_HEIGHT = 50.0f;  ///< Minimum allowed height for pipes
    static constexpr float MAX_HEIGHT = 400.0f; ///< Maximum allowed height for pipes

    float x_position;        ///< Current X coordinate of the pipe
    float top_height;        ///< Height of the top pipe section
    float bottom_y;          ///< Y coordinate of the bottom pipe section
    float bottom_height;     ///< Height of the bottom pipe section
    bool passed;             ///< Flag indicating whether bird has passed this pipe
};

#endif // PIPE_H