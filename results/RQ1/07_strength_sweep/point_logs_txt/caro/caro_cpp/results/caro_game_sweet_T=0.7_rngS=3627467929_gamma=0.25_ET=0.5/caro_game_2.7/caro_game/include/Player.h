#ifndef TICTACTOE_PLAYER_H
#define TICTACTOE_PLAYER_H

class Player {
public:
    Player() = default;
    ~Player() = default;
    
    void place_mark(int position);
};

#endif // TICTACTOE_PLAYER_H