#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int points_;

public:
    /**
     * Constructor for Score class
     * @param points Initial score value (default is 0)
     */
    explicit Score(int points = 0);

    /**
     * Updates the score by adding points
     * @param points Number of points to add
     */
    void update(int points);

    /**
     * Gets the current score
     * @return Current score value
     */
    int getPoints() const;
};

#endif // SCORE_H