#ifndef TICTACTOE_PLAYER_H
#define TICTACTOE_PLAYER_H

#include <vector>

class Player {
public:
    Player();
    ~Player();

    void place_mark(int position);
    const std::vector<int>& get_marks() const;

private:
    std::vector<int> marks_;
};

#endif // TICTACTOE_PLAYER_H