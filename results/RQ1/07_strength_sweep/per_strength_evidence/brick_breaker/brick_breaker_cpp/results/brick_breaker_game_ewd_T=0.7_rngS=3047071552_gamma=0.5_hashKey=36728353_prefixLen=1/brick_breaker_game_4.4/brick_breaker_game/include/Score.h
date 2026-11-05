#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int points_;

public:
    /**
     * Constructor for Score class
     * Initializes the score to zero
     */
    Score();

    /**
     * Updates the score by adding the specified points
     * @param points Points to add to the current score
     */
    void update(int points);

    /**
     * Gets the current score
     * @return Current score value
     */
    int getScore() const;
};

#endif // SCORE_H