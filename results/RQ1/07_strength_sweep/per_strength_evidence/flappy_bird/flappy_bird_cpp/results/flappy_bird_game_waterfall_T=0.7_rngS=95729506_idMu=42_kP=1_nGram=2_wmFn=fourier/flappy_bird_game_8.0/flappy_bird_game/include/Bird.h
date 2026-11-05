#ifndef BIRD_H
#define BIRD_H

/**
 * @brief Bird class represents the flappy bird entity in the game
 * 
 * This class encapsulates the behavior and state of the bird,
 * including its position, velocity, and flapping mechanics.
 */
class Bird {
public:
    /**
     * @brief Construct a new Bird object
     * 
     * Initializes the bird with default starting position and physics properties.
     */
    Bird();

    /**
     * @brief Make the bird flap its wings
     * 
     * Applies an upward impulse to the bird, counteracting gravity.
     */
    void flap();

    /**
     * @brief Update the bird's position based on gravity and velocity
     * 
     * This method should be called each frame to simulate the bird's movement.
     */
    void fall();

    /**
     * @brief Get the current Y position of the bird
     * 
     * @return float The vertical position of the bird
     */
    float getY() const;

    /**
     * @brief Get the current velocity of the bird
     * 
     * @return float The vertical velocity of the bird
     */
    float getVelocity() const;

private:
    static constexpr float INITIAL_Y = 250.0f;  ///< Initial Y position of the bird
    static constexpr float GRAVITY = 0.5f;     ///< Acceleration due to gravity
    static constexpr float FLAP_STRENGTH = -8.0f; ///< Strength of the flap impulse
    
    float y_position_;   ///< Current vertical position
    float velocity_;     ///< Current vertical velocity
};

#endif // BIRD_H