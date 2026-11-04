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
     * @brief Generate a new pipe at the right edge of the screen.
     * 
     * This method resets the pipe's position to the far right
     * and randomizes its vertical position to create a new obstacle.
     */
    void generate();

    /**
     * @brief Get the x-coordinate of the pipe's left edge.
     * 
     * @return float The horizontal position of the pipe.
     */
    float getX() const;

    /**
     * @brief Get the height of the top pipe section.
     * 
     * @return float The height of the upper portion of the pipe.
     */
    float getTopHeight() const;

    /**
     * @brief Get the height of the bottom pipe section.
     * 
     * @return float The height of the lower portion of the pipe.
     */
    float getBottomHeight() const;

    /**
     * @brief Check if the pipe has moved off the left side of the screen.
     * 
     * @return true If the pipe is no longer visible on screen.
     * @return false If the pipe is still visible on screen.
     */
    bool isOffScreen() const;

    /**
     * @brief Check if the bird has passed the pipe (for scoring).
     * 
     * @return true If the bird has passed this pipe.
     * @return false If the bird hasn't passed this pipe yet.
     */
    bool hasBeenPassed() const;

    /**
     * @brief Mark the pipe as passed by the bird.
     * 
     * This method should be called when the bird successfully passes through the pipe.
     */
    void markAsPassed();

private:
    static constexpr float SPEED = 3.0f;          ///< Speed at which pipes move left
    static constexpr float WIDTH = 80.0f;         ///< Width of the pipe
    static constexpr float GAP = 200.0f;          ///< Vertical gap between top and bottom pipes
    static constexpr float SCREEN_WIDTH = 800.0f; ///< Width of the game screen
    
    float x_position;        ///< Current horizontal position
    float top_height;        ///< Height of the top pipe section
    float bottom_height;     ///< Height of the bottom pipe section
    bool passed;             ///< Flag indicating whether bird has passed this pipe
};

#endif // PIPE_H