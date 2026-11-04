"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal win for Player X
    after exactly nine moves, starting with Player X as the first player.

    Returns:
        The CaroGame instance in its final state after the demo sequence.
    """
    # Initialize the game with default 15x15 board and Player X as first player
    game = CaroGame()
    
    # Canonical nine-move horizontal win sequence for Player X
    # Positions: (row, col) coordinates
    moves = [
        (7, 5),  # X plays at center-left
        (8, 5),  # O plays below X
        (7, 6),  # X plays to the right of first X
        (8, 6),  # O plays below second X
        (7, 7),  # X plays to the right of second X
        (8, 7),  # O plays below third X
        (7, 8),  # X plays to the right of third X
        (8, 8),  # O plays below fourth X
        (7, 9),  # X plays to the right of fourth X - this creates a horizontal 5-in-a-row
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as required
    print(f"Status: {final_game.status().value}")