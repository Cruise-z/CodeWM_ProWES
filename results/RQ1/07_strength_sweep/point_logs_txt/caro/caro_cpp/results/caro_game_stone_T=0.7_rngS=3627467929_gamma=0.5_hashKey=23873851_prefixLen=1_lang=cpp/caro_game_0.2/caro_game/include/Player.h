#ifndef TICTACTOE_PLAYER_H
#define TICTACTOE_PLAYER_H

class Player {
public:
    Player() = default;
    virtual ~Player() = default;
    
    // Place a mark at the specified position
    virtual void place_mark(int position) = 0;
};

#endif // TICTACTOE_PLAYER_H