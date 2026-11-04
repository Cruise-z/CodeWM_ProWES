#ifndef TICTACTOE_PLAYER_H
#define TICTACTOE_PLAYER_H

class Player {
public:
    Player() = default;
    virtual ~Player() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Player(const Player&) = delete;
    Player& operator=(const Player&) = delete;
    
    /**
     * Place a mark at the specified position
     * @param position The position where the mark should be placed (0-8 for a 3x3 board)
     */
    virtual void place_mark(int position) = 0;
};

#endif // TICTACTOE_PLAYER_H