#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int points_;

public:
    /**
     * Constructs a new Score object with zero points.
     */
    Score();

    /**
     * Updates the score by adding the specified points.
     * 
     * @param points The points to add to the current score
     */
    void update(int points);

    /**
     * Gets the current score.
     * 
     * @return The current score
     */
    int get_score() const;
};

#endif // SCORE_H