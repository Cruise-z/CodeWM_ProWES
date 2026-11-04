#ifndef TICTACTOE_PLAYER_H
#define TICTACTOE_PLAYER_H

class Player {
public:
    Player() = default;
    ~Player() = default;
    
    // Place a mark at the specified position
    // Returns true if the move was valid, false otherwise
    bool place_mark(int position);
};

#endif // TICTACTOE_PLAYER_H