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
    # These coordinates are chosen to create a horizontal line of 5 stones
    # starting from row 7, col 0, continuing to col 4, then 5-8 for the win
    moves = [
        (7, 0),  # X
        (8, 0),  # O
        (7, 1),  # X
        (8, 1),  # O
        (7, 2),  # X
        (8, 2),  # O
        (7, 3),  # X
        (8, 3),  # O
        (7, 4),  # X - completes 5 in a row horizontally, X wins
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")