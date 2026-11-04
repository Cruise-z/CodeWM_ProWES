"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player.X on the ninth move.
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new game with default settings
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence that results in a horizontal win for X
    # These coordinates are chosen to create a continuous line of 5 X's horizontally
    moves = [
        (7, 6),  # X plays at (7,6)
        (7, 5),  # O plays at (7,5)
        (7, 7),  # X plays at (7,7)
        (7, 4),  # O plays at (7,4)
        (7, 8),  # X plays at (7,8)
        (7, 3),  # O plays at (7,3)
        (7, 9),  # X plays at (7,9)
        (7, 2),  # O plays at (7,2)
        (7, 10), # X plays at (7,10) - completes 5 in a row
    ]
    
    # Execute all moves in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")