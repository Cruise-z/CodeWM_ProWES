"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. All moves are valid and within bounds.

    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Initialize game with default 15x15 board and Player X starting
    game = CaroGame(size=15, first_player=Player.X)
    
    # Canonical nine-move sequence that leads to X win
    # These are the exact coordinates for a horizontal win in the top row
    moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
        (0, 4),  # X - wins here
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get final game state
    final_game = run_demo()
    
    # Print the final status as required
    print(f"Status: {final_game.status().value}")