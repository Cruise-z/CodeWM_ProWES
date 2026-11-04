#ifndef TICTACTOE_PLAYER_H
#define TICTACTOE_PLAYER_H

class Player {
public:
    Player();
    ~Player();

    void place_mark(int position);
};

#endif // TICTACTOE_PLAYER_H