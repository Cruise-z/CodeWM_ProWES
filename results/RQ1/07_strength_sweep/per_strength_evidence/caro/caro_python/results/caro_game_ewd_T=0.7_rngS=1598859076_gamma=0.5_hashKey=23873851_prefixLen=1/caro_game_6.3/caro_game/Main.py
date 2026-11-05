"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win scenario."""
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal X win pattern:
    # 0th move (X): (7,3) - Row 7, Column 3 (1-based index would be (8,4))
    # 1st move (O): (7,4) - Row 7, Column 4  
    # 2nd move (X): (7,5) - Row 7, Column 5
    # 3rd move (O): (7,6) - Row 7, Column 6
    # 4th move (X): (7,7) - Row 7, Column 7
    # 5th move (O): (7,8) - Row 7, Column 8
    # 6th move (X): (7,9) - Row 7, Column 9
    # 7th move (O): (7,10) - Row 7, Column 10
    # 8th move (X): (7,11) - Row 7, Column 11 -> Should trigger X win
    moves: List[tuple[int, int]] = [
        (7, 3),  # 0th: (8,4) - Row 7, Column 3 (1-based index would be (8,4))
        (7, 4),  # 1st: (8,5) - Row 7, Column 4
        (7, 5),  # 2nd: (8,6) - Row 7, Column 5  
        (7, 6),  # 3rd: (8,7) - Row 7, Column 6
        (7, 7),  # 4th: (8,8) - Row 7, Column 7
        (7, 8),  # 5th: (8,9) - Row 7, Column 8
        (7, 9),  # 6th: (8,10) - Row 7, Column 9
        (7, 10), # 7th: (8,11) - Row 7, Column 10
        (7, 11), # 8th: (8,12) - Row 7, Column 11 -> Should trigger X win
    ]
    
    # Execute each move
    for row, col in moves:
        game.move(row, col)
    
    return game
    

if __name__ == "__main__":
    # Execute canonical demo
    final_game = run_demo()
    # Print final game state
    print(f"Status: {final_game.status().value}")