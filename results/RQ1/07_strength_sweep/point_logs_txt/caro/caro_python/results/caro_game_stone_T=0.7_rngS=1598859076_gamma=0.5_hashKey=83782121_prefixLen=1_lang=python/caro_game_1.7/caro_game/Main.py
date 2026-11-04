"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal line of five X's starting at (7, 0),
    then places O's to block and create a win condition on the ninth move.
    This demonstrates the game's core mechanics and win detection.

    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal win
    # These coordinates are chosen to create a horizontal line of 5 X's on row 7
    # and then block with O's before completing the win on the ninth move
    moves = [
        (7, 0),  # X places at (7, 0)
        (6, 0),  # O places at (6, 0)
        (7, 1),  # X places at (7, 1)
        (6, 1),  # O places at (6, 1)
        (7, 2),  # X places at (7, 2)
        (6, 2),  # O places at (6, 2)
        (7, 3),  # X places at (7, 3)
        (6, 3),  # O places at (6, 3)
        (7, 4),  # X places at (7, 4) - creates horizontal win for X
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print final game status
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()