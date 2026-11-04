#ifndef PIPE_H
#define PIPE_H

/**
 * @brief Pipe class represents the pipes in the Flappy Bird game
 * 
 * This class manages the generation, positioning, and movement of pipes
 * in the game. Pipes come in pairs (top and bottom) and move from right to left.
 */
class Pipe {
public:
    /**
     * @brief Construct a new Pipe object
     * 
     * Initializes the pipe with default properties and sets up the pipe pair
     */
    Pipe();

    /**
     * @brief Move the pipes to the left
     * 
     * Updates the position of the pipes based on the game's scrolling speed
     */
    void move();

    /**
     * @brief Generate a new pair of pipes
     * 
     * Creates a new pair of top and bottom pipes at a random height
     * 
     * @return true if pipe pair was successfully generated
     * @return false if generation failed
     */
    bool generate();

    /**
     * @brief Get the x position of the pipe
     * 
     * @return float The horizontal position of the pipe
     */
    float getX() const;

    /**
     * @brief Get the top pipe's y position
     * 
     * @return float The vertical position of the top pipe
     */
    float getTopY() const;

    /**
     * @brief Get the top pipe's height
     * 
     * @return float The height of the top pipe
     */
    float getTopHeight() const;

    /**
     * @brief Get the bottom pipe's y position
     * 
     * @return float The vertical position of the bottom pipe
     */
    float getBottomY() const;

    /**
     * @brief Get the bottom pipe's height
     * 
     * @return float The height of the bottom pipe
     */
    float getBottomHeight() const;

    /**
     * @brief Check if the pipe has passed the bird
     * 
     * Used to determine when to update the score
     * 
     * @return true if the pipe has passed the bird's x position
     * @return false otherwise
     */
    bool hasPassed() const;

    /**
     * @brief Reset the pipe state
     * 
     * Resets the pipe to its initial state
     */
    void reset();

private:
    static constexpr float kPipeSpeed = 3.0f;        ///< Speed at which pipes move left
    static constexpr float kPipeWidth = 80.0f;       ///< Width of each pipe
    static constexpr float kGapSize = 200.0f;        ///< Vertical gap between top and bottom pipes
    static constexpr float kPipeSpawnX = 600.0f;     ///< X position where new pipes spawn
    
    float x_position_;         ///< Current horizontal position of the pipe pair
    float top_height_;         ///< Height of the top pipe
    float bottom_y_;           ///< Y position of the bottom pipe
    float bottom_height_;      ///< Height of the bottom pipe
    bool passed_;              ///< Flag indicating if the pipe has been passed by the bird
};

#endif // PIPE_H