"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This is a deterministic demonstration of the game
    engine's behavior.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Create a new game with default settings
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X win
    # These coordinates are chosen to create a horizontal line of 5 X's
    moves = [
        (7, 5),  # X move 1
        (7, 6),  # O move 1
        (7, 4),  # X move 2
        (7, 7),  # O move 2
        (7, 3),  # X move 3
        (7, 8),  # O move 3
        (7, 2),  # X move 4
        (7, 9),  # O move 4
        (7, 1),  # X move 5 - completes horizontal line of 5
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game

if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final game status
    print(f"Status: {final_game.status().value}")