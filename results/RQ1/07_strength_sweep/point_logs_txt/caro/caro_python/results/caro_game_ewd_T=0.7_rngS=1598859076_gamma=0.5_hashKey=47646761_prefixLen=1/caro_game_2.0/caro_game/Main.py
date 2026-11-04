"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This is a deterministic demonstration of the game.
    
    Returns:
        The final CaroGame instance after all moves have been executed.
    """
    # Initialize game with default 15x15 board and Player X starting
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X win
    # These coordinates are chosen to create a horizontal line of 5 X's
    # on the first row (row 0) after the ninth move
    
    # Moves 1-8: Player X places stones horizontally
    moves = [
        (0, 0),  # X at (0, 0)
        (1, 0),  # O at (1, 0)
        (0, 1),  # X at (0, 1)
        (1, 1),  # O at (1, 1)
        (0, 2),  # X at (0, 2)
        (1, 2),  # O at (1, 2)
        (0, 3),  # X at (0, 3)
        (1, 3),  # O at (1, 3)
    ]
    
    # Move 9: Player X completes the five-in-a-row at (0, 4) to win
    moves.append((0, 4))  # X wins at (0, 4)
    
    # Execute all moves
    for row, col in moves:
        game.move(row, col)
    
    return game

if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status as required
    print(f"Status: {final_game.status().value}")