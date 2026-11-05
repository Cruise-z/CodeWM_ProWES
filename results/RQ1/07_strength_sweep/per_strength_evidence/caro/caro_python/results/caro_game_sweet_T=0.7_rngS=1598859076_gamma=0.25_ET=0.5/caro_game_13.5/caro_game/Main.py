""" entrypoint for the Caro game demonstrating the canonical nine-move sequence."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demonstration sequence.

    Executes moves that: 
    1. Establish a horizontal line of 5 X Stones in the fourth row: (3, 0) through (3, 4)
    2. Then add two more X Stones making exactly 7 in a row: (3, 5) and (3, 6) 
    3. Then add two more that cannot make another connected line yet: (3, 7) and (3, 8)

    After these, PlayerX makes a winning move to form five consecutive X Stones in a 
    horizontal line on the board on row 3 at the very right, completing the game.
    A typical sequence would be (row, col)=

    Moves 1-5: Player X, Row 3
       Col: 0 -> 1 -> 2 -> 3 -> 4 
               (horizontal: makes a line of 5 in a row)
    Moves 6-7: Player X, Row 3
       Col: 5 -> 6 (making line of 7 in a row)
    Moves 8-9: Player O, Row 3
       Col: 7 -> 8

    After 9 moves, Player X Wins 

    Returns:
        The final state of the game.
    """
    # Construct Game - Fixed starting player for determinism 
    game = CaroGame(size=15, first_player=Player.X)
    
    # Move List for the demo
    demo_moves = [
        (3, 0), (3, 1), (3, 2), (3, 3), (3, 4),   # X forms initial 5-in-a-row  
        (3, 5), (3, 6),                           # X extends  a line of 7 
        (3, 7), (3, 8)                            # O tries to counter on right
    ]

    # Play demo
    for row, col in demo_moves:
        game.move(row, col )
    
    # Output result  
    print(f"Status: {game.status().value}")
    

    return game


if __name__ == "__main__":
    run_demo()