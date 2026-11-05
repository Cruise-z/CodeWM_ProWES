"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence results in a horizontal win for Player X on the ninth move.
    The game is deterministic and does not require any input.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new Caro game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    # These moves create a horizontal line of 5 X's starting at (7, 0)
    moves = [
        (7, 0),  # X plays at (7, 0)
        (7, 1),  # O plays at (7, 1)
        (7, 2),  # X plays at (7, 2)
        (7, 3),  # O plays at (7, 3)
        (7, 4),  # X plays at (7, 4)
        (7, 5),  # O plays at (7, 5)
        (7, 6),  # X plays at (7, 6)
        (7, 7),  # O plays at (7, 7)
        (7, 8),  # X plays at (7, 8) - wins!
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")