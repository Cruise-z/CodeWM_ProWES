#ifndef TICTACTOE_PLAYER_H
#define TICTACTOE_PLAYER_H

class Player {
public:
    Player() = default;
    ~Player() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Player(const Player&) = delete;
    Player& operator=(const Player&) = delete;
    
    /**
     * Place a mark at the specified position
     * @param position The position (0-8) where the mark should be placed
     */
    void place_mark(int position);
};

#endif // TICTACTOE_PLAYER_H