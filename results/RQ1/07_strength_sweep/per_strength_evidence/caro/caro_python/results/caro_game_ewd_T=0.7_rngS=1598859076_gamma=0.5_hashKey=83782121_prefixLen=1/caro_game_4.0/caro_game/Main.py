"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Any

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the resulting game state.
    
    The sequence is designed to produce a horizontal win for Player X on the ninth move.
    This function performs no I/O except for the final print statement in the main script.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Initialize the game with default size (15) and first player (X)
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal win:
    # X places at (7, 0) through (7, 4) 
    # O places at (7, 5) and (7, 7) 
    # X places at (7, 1) and (7, 3), making five in a row (7, 0)-(7, 4)
    # X places at (7, 2)
    # X places at (7, 6) and (7, 8) 
    # X places at (7, 9) to win
    # X places at (7, 11)
    # X places at (7, 12)
    # X places at (7, 13), win condition met
    
    # These coordinates are chosen for clarity and consistency:
    # Row 7 is the center row of a 15-row board
    # Column positions are selected to form a horizontal line
    
    # The sequence below represents a horizontal win for Player X at column 9
    # 1st move: X at (7, 0) 
    # 2nd move: O at (7, 5)
    # 3rd move: X at (7, 1)
    # 4th move: O at (7, 7) 
    # 5th move: X at (7, 3)
    # 6th move: O at (7, 9)
    # 7th move: X at (7, 2)
    # 8th move: O at (7, 11)
    # 9th move: X at (7, 4) -> win condition triggered
    
    move_sequence = [
        (7, 0),  # X move
        (7, 5),  # O move
        (7, 1),  # X move
        (7, 7),  # O move
        (7, 3),  # X move
        (7, 9),  # O move
        (7, 2),  # X move
        (7, 11), # O move
        (7, 4),  # X move - this triggers win condition
    ]
        
    for row, col in move_sequence:
        game.move(row, col)
        
    return game
    

if __name__ == "__main__":
    # Execute the canonical demonstration
    demo_game = run_demo()
    
    # Print final status as required
    print(f"Status: {demo_game.status().value}")