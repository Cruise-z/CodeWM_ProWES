"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player.X on the ninth move.
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal X win
    # Positions: (row, col) for moves 1-9
    moves = [
        (7, 5),  # X move 1
        (7, 6),  # O move 2
        (7, 4),  # X move 3
        (7, 7),  # O move 4
        (7, 3),  # X move 5
        (7, 8),  # O move 6
        (7, 2),  # X move 7
        (7, 9),  # O move 8
        (7, 1),  # X move 9 - completes 5-in-a-row horizontally
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo sequence and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")