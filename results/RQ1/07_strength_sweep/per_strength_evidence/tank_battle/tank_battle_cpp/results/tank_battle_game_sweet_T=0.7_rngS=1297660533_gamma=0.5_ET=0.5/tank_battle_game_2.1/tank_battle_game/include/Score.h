#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the game score and tracks destroyed tanks.
 * 
 * The Score class is responsible for maintaining the player's score
 * and tracking how many tanks have been destroyed during the game.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of 0.
     */
    Score();

    /**
     * @brief Destroy the Score object.
     */
    ~Score();

    /**
     * @brief Update the score by adding points.
     * 
     * @param points Points to add to the current score
     */
    void update(int points);

    /**
     * @brief Get the current score.
     * 
     * @return int Current score value
     */
    int get_score() const;

private:
    int score_;  //!< Current score value
};

#endif // SCORE_H