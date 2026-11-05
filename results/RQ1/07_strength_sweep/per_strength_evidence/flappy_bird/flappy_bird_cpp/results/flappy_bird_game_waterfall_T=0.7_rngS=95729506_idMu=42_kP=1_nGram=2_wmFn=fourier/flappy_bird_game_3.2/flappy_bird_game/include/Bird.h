#ifndef BIRD_H
#define BIRD_H

/**
 * @brief Bird class represents the flappy bird entity in the game.
 * 
 * This class manages the bird's position, velocity, and movement mechanics
 * including flapping and falling due to gravity.
 */
class Bird {
public:
    /**
     * @brief Construct a new Bird object with default parameters
     */
    Bird();

    /**
     * @brief Perform a flap action, changing the bird's velocity
     * 
     * This method simulates the bird flapping its wings, which causes an upward
     * change in velocity.
     */
    void flap();

    /**
     * @brief Apply gravity to the bird, making it fall
     * 
     * This method updates the bird's position based on its current velocity
     * and the gravitational pull.
     */
    void fall();

    /**
     * @brief Get the current Y position of the bird
     * 
     * @return float The Y coordinate of the bird's position
     */
    float getY() const;

    /**
     * @brief Get the current velocity of the bird
     * 
     * @return float The vertical velocity of the bird
     */
    float getVelocity() const;

private:
    static constexpr float kGravity = 0.5f;     ///< Acceleration due to gravity
    static constexpr float kFlapStrength = -8.0f; ///< Strength of a flap action
    static constexpr float kInitialY = 250.0f;  ///< Initial Y position of the bird
    
    float y_position_;   ///< Current Y coordinate of the bird
    float velocity_;     ///< Current vertical velocity of the bird
};

#endif // BIRD_H