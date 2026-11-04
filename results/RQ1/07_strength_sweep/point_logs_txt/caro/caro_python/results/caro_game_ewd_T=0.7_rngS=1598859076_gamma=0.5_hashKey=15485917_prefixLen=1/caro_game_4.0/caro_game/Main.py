"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal X win on the ninth move.
    The board is 15x15 with Player.X starting first.

    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence for X
    # Move coordinates (row, col) for a horizontal win at row 7
    moves = [
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),  # First five moves by X
        (7, 6), (7, 7), (7, 8), (7, 9)           # Next four moves, skipping (7, 5) for O
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")