"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    This function performs the exact sequence of moves that results in a horizontal
    win for player X on the ninth move. It returns the final game state after
    executing these moves.
    
    Returns:
        A CaroGame instance in the final state after nine moves.
    """
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for a horizontal win by X
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 5), (6, 5), (7, 8), (6, 8), 
        (7, 9)  # This move completes the five-in-a-row for X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().name}")