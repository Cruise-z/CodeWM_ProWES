"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This is a deterministic demonstration of the game
    engine's behavior.
    
    Returns:
        The game state after executing all nine moves.
    """
    # Initialize game with default 15x15 board and Player X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence that results in X win
    moves = [
        (7, 5), (6, 5), (7, 6), (6, 6), 
        (7, 7), (6, 7), (7, 8), (6, 8), 
        (7, 9)
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")