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
     * across the screen.
     */
    void move();

    /**
     * @brief Generates a new pipe at the right edge of the screen
     * 
     * Creates a new pipe pair (top and bottom) at the rightmost position
     * with appropriate gaps for the bird to pass through.
     */
    void generate();

    /**
     * @brief Gets the pipe's current x-coordinate
     * 
     * @return float The pipe's horizontal position
     */
    float getX() const;

    /**
     * @brief Gets the pipe's gap position
     * 
     * @return float The vertical position of the gap between top and bottom pipes
     */
    float getGapPosition() const;

    /**
     * @brief Checks if the pipe has moved off the left side of the screen
     * 
     * @return bool True if the pipe is no longer visible on screen
     */
    bool isOffScreen() const;

    /**
     * @brief Checks if the bird has passed the pipe
     * 
     * Determines whether the bird has successfully flown past this pipe,
     * which is used for scoring.
     * 
     * @param birdY The bird's current y-coordinate
     * @return bool True if the bird has passed the pipe
     */
    bool hasPassed(float birdY) const;

private:
    float x_;              ///< Current x-coordinate of the pipe
    float gap_position_;   ///< Vertical position of the gap between top and bottom pipes
    static constexpr float SPEED_ = 3.0f;       ///< Horizontal movement speed
    static constexpr float WIDTH_ = 80.0f;      ///< Width of the pipe
    static constexpr float GAP_SIZE_ = 200.0f;  ///< Height of the gap between pipes
    static constexpr float SCREEN_WIDTH_ = 800.0f; ///< Width of the game screen
};

#endif // PIPE_H