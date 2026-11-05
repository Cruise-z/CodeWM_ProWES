"""Entry point for the Caro game demo.

This script executes the canonical nine-move sequence to demonstrate
a horizontal win by Player X, then prints the final game status once and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demo and return the final game state.

    The sequence results in Player X winning horizontally on the ninth move.
    This function is deterministic and does not perform any I/O except the final print.
    
    Returns:
        The CaroGame instance in its final state after the demo.
    """
    # Initialize game with default 15x15 board and Player X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal win by X
    # These coordinates are chosen to produce a win on the 9th move
    moves = [
        (7, 2),  # X
        (7, 1),  # O
        (7, 3),  # X
        (7, 0),  # O
        (7, 4),  # X
        (6, 0),  # O
        (7, 5),  # X
        (8, 0),  # O
        (7, 6),  # X (wins horizontally)
    ]
    
    # Execute moves sequentially
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Run the demo and print the final game status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")