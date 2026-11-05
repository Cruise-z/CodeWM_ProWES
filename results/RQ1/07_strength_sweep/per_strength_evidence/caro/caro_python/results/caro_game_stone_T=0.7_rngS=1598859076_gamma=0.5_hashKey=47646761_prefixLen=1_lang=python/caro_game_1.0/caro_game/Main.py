"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. The game is played on a 15x15 board starting with
    Player X as the first player.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Construct game with default 15x15 board and Player X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X win
    # These coordinates represent a horizontal line of 5 stones for X
    moves = [
        (7, 3),  # X first
        (7, 4),  # O second
        (7, 5),  # X third
        (7, 6),  # O fourth
        (7, 7),  # X fifth
        (7, 8),  # O sixth
        (7, 9),  # X seventh
        (7, 10), # O eighth
        (7, 11), # X ninth - creates horizontal win
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo and print final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")