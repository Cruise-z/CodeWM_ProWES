"""Entry point for the Caro game demonstration.

This module executes the canonical nine-move sequence to demonstrate
a horizontal win by Player X, then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Run the canonical nine-move demo sequence.
    
    Executes exactly nine moves: five by X, four by O, ending with X winning
    horizontally. Returns the final game state.
    
    Returns:
        CaroGame: The game instance in its final state after the demo sequence.
    """
    # Initialize game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence that results in X winning horizontally
    # Positions chosen to create a horizontal line of 5 for X on the 9th move
    moves = [
        (7, 6),  # X: First move
        (7, 7),  # O: Second move
        (7, 5),  # X: Third move
        (7, 8),  # O: Fourth move
        (7, 4),  # X: Fifth move
        (7, 9),  # O: Sixth move
        (7, 3),  # X: Seventh move
        (7, 10), # O: Eighth move
        (7, 2),  # X: Ninth move (winning move)
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get final game state
    final_game = run_demo()
    
    # Print single status line as required
    print(f"Status: {final_game.status().value}")