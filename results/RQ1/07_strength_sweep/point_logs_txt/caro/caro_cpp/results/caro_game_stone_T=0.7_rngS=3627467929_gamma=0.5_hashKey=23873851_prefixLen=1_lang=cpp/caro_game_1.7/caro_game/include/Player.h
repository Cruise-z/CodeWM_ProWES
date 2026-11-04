#ifndef PLAYER_H
#define PLAYER_H

// Forward declaration to avoid circular dependency
class Rules;

class Player {
public:
    /**
     * Constructor for Player
     */
    Player();

    /**
     * Destructor for Player
     */
    ~Player();

    /**
     * Place a mark at the specified position
     * @param position The position where the mark should be placed
     */
    void place_mark(int position);

private:
    // Player's marks storage - could be implemented as a bitboard or array
    // For simplicity, we'll use an array to store positions
    static const int BOARD_SIZE = 9;
    bool marks_[BOARD_SIZE];
};

#endif // PLAYER_H