#ifndef PLAYER_H
#define PLAYER_H

class Player {
public:
    Player();
    ~Player();
    
    /**
     * Places a mark on the board at the specified position
     * @param position The position (0-8) where the mark should be placed
     */
    void place_mark(int position);
};

#endif // PLAYER_H