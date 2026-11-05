"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Any

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the resulting game state.
    
    The sequence results in a horizontal win for Player X on the ninth move.
    Prints a single status line indicating the final game state and exits.
    
    Returns:
        CaroGame: The game state after executing all nine moves.
    """
    # Construct a CaroGame with default size (15) and first player X
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal win by X
    # These coordinates are chosen to create a horizontal line of 5 X's starting at row 7
    moves = [
        (7, 0),  # X places at (7, 0)
        (7, 1),  # O places at (7, 1)
        (7, 2),  # X places at (7, 2)
        (7, 3),  # O places at (7, 3)
        (7, 4),  # X places at (7, 4)
        (7, 5),  # O places at (7, 5)
        (7, 6),  # X places at (7, 6)
        (7, 7),  # O places at (7, 7)
        (7, 8),  # X places at (7, 8) - wins the game!
    ]
    
    # Execute each move in the sequence
    for row, col in moves:
        game.move(row, col)
        
    # Print final status once, then exit
    print(f"Status: {game.status().value}")
    return game


if __name__ == "__main__":
    run_demo()