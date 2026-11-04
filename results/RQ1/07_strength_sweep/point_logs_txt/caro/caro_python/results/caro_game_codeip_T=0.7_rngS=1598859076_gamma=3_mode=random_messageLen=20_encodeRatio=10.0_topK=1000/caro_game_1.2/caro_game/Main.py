"""Entry point for the Caro game demonstration.

This script executes the canonical nine-move sequence to demonstrate
a horizontal win by Player X, then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demo and return the final game state.
    
    The sequence places X at (7, 0) through (7, 8), with O placed at (6, 0) 
    through (6, 7) to block the win. The ninth move by X at (7, 8) creates 
    a horizontal line of five X stones, winning the game.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal win by X
    # Moves are: (7, 0) X, (6, 0) O, (7, 1) X, (6, 1) O, (7, 2) X, 
    # (6, 2) O, (7, 3) X, (6, 3) O, (7, 4) X, (6, 4) O, (7, 5) X, 
    # (6, 5) O, (7, 6) X, (6, 6) O, (7, 7) X, (6, 7) O, (7, 8) X
    # But to make a win in exactly 9 moves, we'll use a shorter sequence:
    # (7, 0) X, (6, 0) O, (7, 1) X, (6, 1) O, (7, 2) X, (6, 2) O, 
    # (7, 3) X, (6, 3) O, (7, 4) X
    
    moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X - this should create a horizontal win for X
    ]
    
    # Execute moves sequentially
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demonstration
    final_game = run_demo()
    
    # Print final status as required
    print(f"Status: {final_game.status().value}")