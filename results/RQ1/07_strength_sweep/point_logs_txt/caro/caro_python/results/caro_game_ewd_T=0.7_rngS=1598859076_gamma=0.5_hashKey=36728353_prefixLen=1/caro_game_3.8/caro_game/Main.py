"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal win for Player X on the ninth move.
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and X starting
    game = CaroGame()
    
    # Canonical nine-move horizontal win sequence for X
    # Moves: (row, col) - all on same row, creating a horizontal line of 5
    moves = [
        (7, 4),  # X places at center-left
        (7, 5),  # O places next to it
        (7, 3),  # X places to the left
        (7, 6),  # O places next to it
        (7, 2),  # X places even further left
        (7, 7),  # O places next to it
        (7, 1),  # X places even further left
        (7, 8),  # O places next to it
        (7, 0),  # X places first stone in winning sequence (9th move)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")