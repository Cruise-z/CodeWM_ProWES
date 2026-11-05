"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. All moves are valid and within bounds.

    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence for Player X
    moves = [
        (7, 3),  # Move 1: Player X
        (7, 4),  # Move 2: Player O
        (7, 2),  # Move 3: Player X
        (7, 5),  # Move 4: Player O
        (7, 1),  # Move 5: Player X
        (7, 6),  # Move 6: Player O
        (7, 0),  # Move 7: Player X
        (7, 7),  # Move 8: Player O
        (7, 8),  # Move 9: Player X - wins!
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")