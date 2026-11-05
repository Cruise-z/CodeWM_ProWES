#ifndef PIPE_H
#define PIPE_H

/**
 * @brief Represents a pipe obstacle in the Flappy Bird game
 * 
 * The Pipe class handles the pipe's physical properties and movement,
 * including generating new pipes and updating their positions.
 */
class Pipe {
public:
    /**
     * @brief Constructs a new Pipe object
     * 
     * Initializes the pipe with default starting position and dimensions.
     */
    Pipe();

    /**
     * @brief Moves the pipe horizontally
     * 
     * Updates the pipe's horizontal position to simulate movement
     * across the screen. This function should be called each frame/update cycle.
     */
    void move();

    /**
     * @brief Generates a new pipe at the right edge of the screen
     * 
     * Creates a new pipe pair (top and bottom) at the far right side
     * of the screen with random height variation.
     */
    void generate();

    /**
     * @brief Gets the x-coordinate of the pipe
     * 
     * @return float The horizontal position of the pipe
     */
    float getX() const;

    /**
     * @brief Gets the gap height of the pipe
     * 
     * @return float The vertical gap between top and bottom pipes
     */
    float getGapHeight() const;

    /**
     * @brief Checks if the pipe has moved off the left side of the screen
     * 
     * @return bool True if the pipe is no longer visible on screen
     */
    bool isOffScreen() const;

    /**
     * @brief Checks if the bird has passed the pipe
     * 
     * Determines if the bird has successfully flown through the gap
     * in this pipe pair.
     * 
     * @param birdX The x-coordinate of the bird
     * @return bool True if the bird has passed the pipe
     */
    bool hasPassed(float birdX) const;

private:
    float x_;              ///< Current horizontal position of the pipe
    float gap_height_;     ///< Height of the gap between top and bottom pipes
    static constexpr float SPEED_ = 3.0f;       ///< Horizontal movement speed
    static constexpr float WIDTH_ = 80.0f;      ///< Width of the pipe
    static constexpr float GAP_MIN_ = 150.0f;   ///< Minimum gap height
    static constexpr float GAP_MAX_ = 250.0f;   ///< Maximum gap height
    static constexpr float SCREEN_WIDTH_ = 800.0f; ///< Width of the game screen
};

#endif // PIPE_H