#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game.
 * 
 * The Score class handles the tracking of the player's score and provides
 * methods to update and retrieve the current score.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score object with an initial score of zero.
     */
    Score();

    /**
     * @brief Destroys the Score object.
     */
    ~Score();

    /**
     * @brief Updates the current score by adding the specified points.
     * 
     * @param points The number of points to add to the current score.
     */
    void update(int points);

    /**
     * @brief Gets the current score.
     * 
     * @return The current score as an integer.
     */
    int get_score() const;

private:
    // Current score of the player
    int score_;
};

#endif // SCORE_H