#ifndef PIPE_H
#define PIPE_H

/**
 * @brief Represents a pipe obstacle in the Flappy Bird game
 * 
 * The Pipe class handles the generation and movement of pipe obstacles,
 * including their positioning and collision detection.
 */
class Pipe {
public:
    /**
     * @brief Constructs a new Pipe object
     * 
     * Initializes the pipe with default position and size
     */
    Pipe();

    /**
     * @brief Moves the pipe horizontally to the left
     * 
     * This method updates the pipe's horizontal position each frame
     */
    void move();

    /**
     * @brief Generates a new pipe at the specified position
     * 
     * @param x The x-coordinate where the pipe should be generated
     */
    void generate(float x);

    /**
     * @brief Gets the current x-position of the pipe
     * 
     * @return float The horizontal position of the pipe
     */
    float getPosition() const;

    /**
     * @brief Gets the gap position of the pipe
     * 
     * @return float The y-coordinate of the gap in the pipe
     */
    float getGapPosition() const;

    /**
     * @brief Checks if the pipe has moved off-screen
     * 
     * @return bool True if the pipe is no longer visible, false otherwise
     */
    bool isOffScreen() const;

    /**
     * @brief Checks if the bird has passed the pipe
     * 
     * @param bird_x The x-coordinate of the bird
     * @return bool True if the bird has passed the pipe, false otherwise
     */
    bool hasBirdPassed(float bird_x) const;

private:
    float position_;     ///< Current horizontal position of the pipe
    float gap_position_; ///< Y-coordinate of the gap in the pipe
    static constexpr float kSpeed_ = 3.0f;     ///< Horizontal movement speed
    static constexpr float kWidth_ = 80.0f;    ///< Width of the pipe
    static constexpr float kGapHeight_ = 200.0f; ///< Height of the gap between pipes
    static constexpr float kOffScreenThreshold_ = -kWidth_; ///< Threshold for off-screen detection
    bool passed_;        ///< Flag indicating if the bird has passed the pipe
};

#endif // PIPE_H