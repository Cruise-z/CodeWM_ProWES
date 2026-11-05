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
     * @brief Construct a new Pipe object with default parameters.
     */
    Pipe();

    /**
     * @brief Move the pipe horizontally to the left.
     * 
     * This method updates the pipe's x-position to simulate movement.
     */
    void move();

    /**
     * @brief Generate a new pipe at a random height.
     * 
     * Creates a new pipe with randomized height and position.
     */
    void generate();

    /**
     * @brief Get the current X position of the pipe.
     * 
     * @return float The X coordinate of the pipe's position.
     */
    float getX() const;

    /**
     * @brief Get the height of the pipe.
     * 
     * @return float The height of the pipe.
     */
    float getHeight() const;

    /**
     * @brief Check if the pipe has passed the bird's position.
     * 
     * @return true If the pipe has passed the bird's x-position.
     * @return false Otherwise.
     */
    bool hasPassed() const;

    /**
     * @brief Mark the pipe as passed.
     * 
     * Sets the internal flag indicating the pipe has been passed.
     */
    void markAsPassed();

private:
    static constexpr float SPEED = 3.0f;         ///< Movement speed of the pipe
    static constexpr float WIDTH = 80.0f;        ///< Width of the pipe
    static constexpr float GAP = 200.0f;         ///< Vertical gap between top and bottom pipes
    static constexpr float MIN_HEIGHT = 50.0f;   ///< Minimum height for pipe generation
    static constexpr float MAX_HEIGHT = 400.0f;  ///< Maximum height for pipe generation

    float x_position;    ///< Current X coordinate of the pipe
    float height;        ///< Height of the pipe
    bool passed;         ///< Flag indicating if the pipe has been passed by the bird
};

#endif // PIPE_H