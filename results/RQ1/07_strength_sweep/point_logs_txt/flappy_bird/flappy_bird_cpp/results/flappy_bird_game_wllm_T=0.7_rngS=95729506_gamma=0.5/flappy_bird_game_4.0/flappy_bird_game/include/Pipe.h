#ifndef PIPE_H
#define PIPE_H

/**
 * @brief Pipe entity class
 * 
 * This class represents the pipes in the Flappy Bird game,
 * handling their generation and movement.
 */
class Pipe {
public:
    /**
     * @brief Constructor for Pipe
     * 
     * Initializes the pipe with default properties.
     */
    Pipe();

    /**
     * @brief Move the pipe horizontally
     * 
     * This method updates the pipe's position to create the illusion
     * of the bird moving through the level.
     */
    void move();

    /**
     * @brief Generate a new pipe pair
     * 
     * Creates a new set of top and bottom pipes at the specified position.
     * 
     * @param x The X position where the pipe pair should be generated
     */
    void generate(float x);

    /**
     * @brief Get the pipe's current X position
     * 
     * @return float The current X coordinate of the pipe
     */
    float getX() const;

    /**
     * @brief Get the pipe's gap position
     * 
     * @return float The Y coordinate of the gap between pipes
     */
    float getGapPosition() const;

    /**
     * @brief Check if the pipe has moved off-screen
     * 
     * @return bool True if the pipe is no longer visible on screen
     */
    bool isOffScreen() const;

    /**
     * @brief Check if the bird has passed the pipe
     * 
     * @return bool True if the bird has passed this pipe
     */
    bool hasPassed() const;

    /**
     * @brief Mark the pipe as passed
     * 
     * Sets the flag indicating that the bird has successfully passed this pipe.
     */
    void markAsPassed();

private:
    float x_;              ///< Current X position of the pipe
    float gap_position_;   ///< Y position of the gap between top and bottom pipes
    bool passed_;          ///< Flag indicating if the bird has passed this pipe
    static constexpr float kSpeed_ = 3.0f;    ///< Horizontal movement speed
    static constexpr float kWidth_ = 80.0f;   ///< Width of the pipe
    static constexpr float kGapSize_ = 200.0f;///< Size of the gap between pipes
};

#endif // PIPE_H