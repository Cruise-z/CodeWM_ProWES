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
     * Applies gravity to the bird's vertical velocity and updates
     * its position accordingly.
     */
    void fall();

    /**
     * @brief Gets the bird's current y-coordinate
     * 
     * @return float The bird's vertical position
     */
    float getY() const;

    /**
     * @brief Gets the bird's current vertical velocity
     * 
     * @return float The bird's vertical speed
     */
    float getVelocity() const;

private:
    float y_;          ///< Current y-coordinate of the bird
    float velocity_;   ///< Current vertical velocity of the bird
    static constexpr float GRAVITY_ = 0.5f;     ///< Acceleration due to gravity
    static constexpr float FLAP_STRENGTH_ = -8.0f; ///< Upward force when flapping
};

#endif // BIRD_H