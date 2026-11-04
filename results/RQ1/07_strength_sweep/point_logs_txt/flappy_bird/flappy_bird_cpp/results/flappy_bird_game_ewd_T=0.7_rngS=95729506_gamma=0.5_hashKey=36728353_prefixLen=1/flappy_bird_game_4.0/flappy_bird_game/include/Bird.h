#ifndef BIRD_H
#define BIRD_H

/**
 * @brief Represents the bird entity in the Flappy Bird game
 * 
 * The Bird class handles the bird's physical properties and movements,
 * including flapping and falling due to gravity.
 */
class Bird {
public:
    /**
     * @brief Constructs a new Bird object
     * 
     * Initializes the bird with default starting position and velocity.
     */
    Bird();

    /**
     * @brief Makes the bird flap its wings
     * 
     * This function applies an upward impulse to the bird,
     * simulating the effect of flapping wings.
     */
    void flap();

    /**
     * @brief Updates the bird's position based on physics
     * 
     * Applies gravity to the bird and updates its vertical position.
     * This function should be called each frame/update cycle.
     */
    void fall();

    /**
     * @brief Gets the current y-coordinate of the bird
     * 
     * @return float The vertical position of the bird
     */
    float getY() const;

    /**
     * @brief Gets the current vertical velocity of the bird
     * 
     * @return float The vertical speed of the bird
     */
    float getVelocity() const;

private:
    float y_;          ///< Current vertical position of the bird
    float velocity_;   ///< Current vertical velocity of the bird
    static constexpr float GRAVITY_ = 0.5f;     ///< Gravity constant
    static constexpr float FLAP_STRENGTH_ = -8.0f; ///< Upward force when flapping
};

#endif // BIRD_H