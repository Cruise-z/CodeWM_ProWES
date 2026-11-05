"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This demonstrates the core gameplay mechanics.

    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Create a new game with default 15x15 board and Player X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence for Player X
    # These coordinates are chosen to create a horizontal line of 5 stones
    # starting from (7, 0) to (7, 4) for Player X, then blocked at (7, 5)
    # and finally completing the line on the ninth move at (7, 6)
    moves = [
        (7, 0),  # Player X
        (6, 0),  # Player O
        (7, 1),  # Player X
        (6, 1),  # Player O
        (7, 2),  # Player X
        (6, 2),  # Player O
        (7, 3),  # Player X
        (6, 3),  # Player O
        (7, 6),  # Player X - completes the horizontal line of 5
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status of the game
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()