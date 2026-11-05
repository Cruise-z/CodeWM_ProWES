"""Execute the canonical nine-move Caro game demo and print the final state."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Run the canonical nine-move demonstration that results in an X win.
    
    Executes moves that: 
    1. Setup a horizontal line of 4 X marks starting at (7, 0)
    2. Win on the 9th move, placing 5th X at (7, 4) 
    Moves follow row-major order: (7,0), (7,1), (7,2), (7,3), (7,4) 
    Then alternate with O's for total of 9 moves
    
    Returns:
        The final state of the game after execution.
    """
    # Construct Game - X starts as first player, standard 15x15 board
    game = CaroGame()
    
    # Setup the board state for the canonical sequence 
    # X positions: (7, 0), (7, 1), (7, 2), (7, 3) 
    # O positions: (7, 4), (7, 5), (7, 6), (7, 7) 
    # X wins by putting 5th Stone at (7, 4) 
    positions = [
        (7, 0),   # X
        (7, 1),   # O  
        (7, 2),   # X
        (7, 3),   # O
        (7, 4),   # X - will form line of 5 and win!
        (7, 5),   # O
        (7, 6),   # X 
        (7, 7),   # O
        (7, 8),   # X
    ]
    
    # Make sequence of moves until win 
    for i, (row, col) in enumerate(positions):
        game.move(row, col)
        
    return game

if __name__ == "__main__":
    # execute main demo
    final_game = run_demo()
    
    # output the game's final state - expect X_WON on row 7, col 4 
    print(f"Status: {final_game.status().value}")