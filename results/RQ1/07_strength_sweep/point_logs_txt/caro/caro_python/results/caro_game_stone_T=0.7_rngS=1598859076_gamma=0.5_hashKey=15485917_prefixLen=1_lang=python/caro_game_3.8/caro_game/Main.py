"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal X win on the ninth move.
    The board is 15x15 with X starting first.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence for X
    # These moves form a horizontal line: X X X X X _ _ _ _ _ _ _ _ _
    moves = [
        (7, 4),  # X at (7,4)
        (7, 3),  # O at (7,3)
        (7, 5),  # X at (7,5)
        (7, 2),  # O at (7,2)
        (7, 6),  # X at (7,6)
        (7, 1),  # O at (7,1)
        (7, 7),  # X at (7,7)
        (7, 0),  # O at (7,0)
        (7, 8),  # X at (7,8) - This should complete a horizontal line of 5 X's
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")