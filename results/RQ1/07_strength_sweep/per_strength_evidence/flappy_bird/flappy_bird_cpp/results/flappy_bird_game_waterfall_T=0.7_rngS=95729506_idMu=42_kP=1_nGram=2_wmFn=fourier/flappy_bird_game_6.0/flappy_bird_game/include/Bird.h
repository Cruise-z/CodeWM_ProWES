#ifndef BIRD_H
#define BIRD_H

/**
 * @brief Bird class represents the flappy bird entity in the game
 * 
 * This class manages the bird's position, velocity, and movement mechanics
 * including flapping and gravitational fall.
 */
class Bird {
public:
    /**
     * @brief Construct a new Bird object
     * 
     * Initializes the bird with default starting position and physics properties
     */
    Bird();

    /**
     * @brief Make the bird flap upward
     * 
     * Applies an upward impulse to the bird's velocity, simulating a flap motion
     */
    void flap();

    /**
     * @brief Apply gravity to make the bird fall
     * 
     * Updates the bird's position based on gravity and current velocity
     */
    void fall();

    /**
     * @brief Get the current Y position of the bird
     * 
     * @return float The vertical position of the bird
     */
    float getY() const;

    /**
     * @brief Get the current Y velocity of the bird
     * 
     * @return float The vertical velocity of the bird
     */
    float getVelocity() const;

private:
    static constexpr float kGravity = 0.5f;     ///< Acceleration due to gravity
    static constexpr float kFlapImpulse = -8.0f; ///< Upward impulse when flapping
    static constexpr float kInitialY = 250.0f;   ///< Initial Y position
    
    float y_position_;   ///< Current vertical position
    float velocity_;     ///< Current vertical velocity
};

#endif // BIRD_H