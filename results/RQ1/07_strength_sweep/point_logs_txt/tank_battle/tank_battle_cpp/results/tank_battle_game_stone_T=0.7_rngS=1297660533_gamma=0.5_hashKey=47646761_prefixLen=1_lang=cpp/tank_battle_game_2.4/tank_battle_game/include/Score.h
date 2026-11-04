#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 */
class Score {
public:
    /**
     * @brief Constructs a new Score object with initial score of 0
     */
    Score();

    /**
     * @brief Updates the score based on whether a hit occurred
     * @param hit true if projectile hit target, false otherwise
     */
    void update(bool hit);

    /**
     * @brief Gets the current score
     * @return Current score value
     */
    int get_score() const;

private:
    int score_;
    static constexpr int kPointsPerHit = 100;
};

#endif // SCORE_H