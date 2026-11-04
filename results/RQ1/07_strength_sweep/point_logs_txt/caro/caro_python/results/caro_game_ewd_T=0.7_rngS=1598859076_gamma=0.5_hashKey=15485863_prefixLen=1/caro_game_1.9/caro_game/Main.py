"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player.X on the ninth move.
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for a horizontal X win
    # Positions chosen to create a horizontal line of 5 X's on the first row
    moves = [
        (0, 0),  # X plays first move
        (1, 0),  # O plays second move
        (0, 1),  # X plays third move
        (1, 1),  # O plays fourth move
        (0, 2),  # X plays fifth move
        (1, 2),  # O plays sixth move
        (0, 3),  # X plays seventh move
        (1, 3),  # O plays eighth move
        (0, 4),  # X plays ninth move - wins horizontally
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")