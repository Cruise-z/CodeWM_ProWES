"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Any

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence results in a horizontal win for Player X on the ninth move.
    This function performs exactly the required moves and exits without
    any loops, input, or randomness.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Construct game with default size 15 and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal win:
    # X places at (7, 0) to (7, 4) then O at (7, 5) and (7, 6)
    # Then X places at (7, 7) and (7, 8) to win with 5 in a row horizontally
    moves = [
        (7, 0),  # X
        (7, 5),  # O
        (7, 1),  # X
        (7, 6),  # O
        (7, 2),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 4),  # X - wins
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")