"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence results in X winning with a horizontal line.
    Returns:
        The game instance in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Define the canonical nine-move sequence for a horizontal X win
    # These coordinates form a horizontal line starting at (7, 0) 
    # with X placing pieces at (7, 0) through (7, 4) for a win on the 9th move
    moves: List[tuple[int, int]] = [
        (7, 0),  # X's 1st move
        (8, 0),  # O's 1st move  
        (7, 1),  # X's 2nd move
        (8, 1),  # O's 2nd move
        (7, 2),  # X's 3rd move
        (8, 2),  # O's 3rd move
        (7, 3),  # X's 4th move
        (8, 3),  # O's 4th move
        (7, 4),  # X's 5th move - wins horizontally (should be 5 in a row)
    ]
    
    # Apply each move in sequence
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Print the final status (should be X_WON after exactly 9 moves)
    print(f"Status: {final_game.status().value}")