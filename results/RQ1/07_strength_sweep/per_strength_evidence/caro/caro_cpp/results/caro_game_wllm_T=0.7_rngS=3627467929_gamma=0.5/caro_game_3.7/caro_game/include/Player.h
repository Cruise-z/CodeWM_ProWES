#ifndef PLAYER_H
#define PLAYER_H

class Player {
public:
    Player() = default;
    ~Player() = default;
    
    void place_mark(int position);
};

#endif // PLAYER_H