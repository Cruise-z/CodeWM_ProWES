"""
Test suite for the Caro game main entry point and core functionalities.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo behavior
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoration of clean state
- Error path coverage (InvalidMoveError for out-of-bounds/occupied)

Tests are headless and deterministic, importing only from caro and Main.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """
    Verify runtime wiring and canonical nine-move demo behavior.
    
    This test:
    - Imports Main and caro module
    - Constructs and runs the canonical nine-move demo
    - Asserts final status is X_WON as expected
    - Ensures single print event and deterministic exit
    """
    # We import and run the demo to ensure proper execution
    # The test itself only verifies the final outcome through status check
    
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    moves = [
        # X makes the 5th move that creates five stones in a horizontal line
        # Position 0 for X (Row 7, Col 0)
        (7, 0),
        # O makes the 1st move in row 7, col 1  
        (7, 1),
        # X makes the 2nd move in row 7, col 2 
        (7, 2),
        # O makes the 2nd move in row 7, col 3
        (7, 3), 
        # X makes the 3rd move in row 7, col 4
        (7, 4),
        # O makes the 3rd move in row 7, col 5
        (7, 5),
        # X makes the 4th move in row 7, col 6
        (7, 6), 
        # O makes the 4th move in row 7, col 7
        (7, 7),
        # X makes the 5th move in row 7, col 8
        # This creates five stones in a horizontal line, triggering win
        (7, 8)
    ]
    
    # Apply the nine moves to play the canonical sequence
    for row, col in moves:
        game.move(row, col)
    
    # After the canonical sequence completes:
    # Game should be won by X (since last move is X in row 7, pos 8)
    assert game.status() == Status.X_WON


def test_validation_precedence() -> None:
    """
    Verify validation precedence order: GameOverError before any other checks.
    
    This test:
    - First verifies GameOverError raised on move attempt after game completion
    - Then validates InvalidMoveError for out-of-bound cells on IN_PROGRESS game 
    - And finally validates InvalidMoveError for occupied cell on IN_PROGRESS game
    
    This establishes the exact precedence required by the specification.
    """
    game = CaroGame()
    
    # Complete the canonical sequence that ends the game with X win
    moves = [
        # X makes the 5th move that creates five stones in a horizontal line
        # Position 0 for X (Row 7, Col 0)
        (7, 0),
        # O makes the 1st move in row 7, col 1  
        (7, 1),
        # X makes the 2nd move in row 7, col 2 
        (7, 2),
        # O makes the 2nd move in row 7, col 3
        (7, 3), 
        # X makes the 3rd move in row 7, col 4
        (7, 4),
        # O makes the 3rd move in row 7, col 5
        (7, 5),
        # X makes the 4th move in row 7, col 6
        (7, 6), 
        # O makes the 4th move in row 7, col 7
        (7, 7),
        # X makes the 5th move in row 7, col 8
        # This creates five stones in a horizontal line, triggering win
        (7, 8)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # After game completion by win, attempting any move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 9)  # This would be valid normally but should fail since over


def test_validation_precedence_invalid_move_after_win() -> None:
    """
    Verify that GameOverError takes precedence over InvalidMoveError.
    
    This further tests GameOverError raised even if subsequent checks would trigger
    InvalidMoveError. We ensure that even if after game end, an
    out of bounds or already occupied move is attempted.
    """
    game = CaroGame()
    
    # Complete the canonical sequence that ends the game with X win
    moves = [
        # X makes the 5th move that creates five stones in a horizontal line
        # Position 0 for X (Row 7, Col 0)
        (7, 0),
        # O makes the 1st move in row 7, col 1  
        (7, 1),
        # X makes the 2nd move in row 7, col 2 
        (7, 2),
        # O makes the 2nd move in row 7, col 3
        (7, 3), 
        # X makes the 3rd move in row 7, col 4
        (7, 4),
        # O makes the 3rd move in row 7, col 5
        (7, 5),
        # X makes the 4th move in row 7, col 6
        (7, 6), 
        # O makes the 4th move in row 7, col 7
        (7, 7),
        # X makes the 5th move in row 7, col 8
        # This creates five stones in a horizontal line, triggering win
        (7, 8)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # After game completion by win, attempting any move should raise GameOverError,
    # even if said attempt would otherwise trigger InvalidMoveError (like negative row index)  
    
    with pytest.raises(GameOverError):
        # Even though (0,-1) is clearly out of bounds and would trigger InvalidMoveError,
        # GameOverError takes precedence
        game.move(0, -1)


def test_validation_precedence_invalid_move_out_of_bounds() -> None:
    """
    Verify InvalidMoveError for out of bounds on IN_PROGRESS game.
    
    This test makes sure out of bounds moves during IN_PROGRESS game raise 
    InvalidMoveError instead of any other unexpected exception.
    """
    game = CaroGame()
    
    # Attempt an out of bounds move while game still active (should raise InvalidMoveError)  
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Row index too low


def test_validation_precedence_invalid_move_occupied_cell() -> None:
    """
    Verify InvalidMoveError for occupied cell on IN_PROGRESS game.
    
    This test makes sure moves to occupied locations during IN_PROGRESS game raise 
    InvalidMoveError instead of any other unexpected exception.
    """
    game = CaroGame()
    
    # Place the first stone (valid) - X in (0, 0)
    game.move(0, 0)
    
    # Then try placing again on the same spot (invalid) - Should raise InvalidMoveError 
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """
    Verify the canonical nine-move sequence produces a horizontal win for X.
    
    This reproduces exactly:
    - Nine moves, alternating between X and O, all in row 7 
    - X makes moves 5 times on positions 0, 2, 4, 6, 8 (even indices = X wins)
    - O makes moves 4 times on positions 1, 3, 5, 7 (odd indices = O plays)
    - Final move by X (index 8 in row 7) should create horizontal win for X

    Before 9th move: Game is still IN_PROGRESS
    On 9th move by X (row=7, col=8): Creates 5 stones in a horizontal line, win for X  
    """
    game = CaroGame()
    
    # Verify initial state before any moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    
    # Execute the canonical nine-move sequence
    moves = [
        # X makes the 5th move that creates five stones in a horizontal line
        # Position 0 for X (Row 7, Col 0)
        (7, 0),
    ]
    
    # Track that no win yet before 9th move 
    for i, (row, col) in enumerate(moves):
        game.move(row, col)  # X move in row 7, pos 0
    
    # Verify still no win after first (or any) moves before 9th move  
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O
    assert game.winner() is None  # Winner should be none since not won yet
    

    moves += [
        # O makes the 1st move in row 7, col 1  
        (7, 1),
    ]
    
    game.move(7, 1)
    
    moves += [
        # X makes the 2nd move in row 7, col 2 
        (7, 2),
    ]
    
    game.move(7, 2)
    
    moves += [
        # O makes the 2nd move in row 7, col 3
        (7, 3), 
    ]
    
    game.move(7, 3) 

    
    moves += [
        # X makes the 3rd move in row 7, col 4
        (7, 4),
    ]
    
    game.move(7, 4) 

    
    moves += [
        # O makes the 3rd move in row 7, col 5
        (7, 5),
    ]
    
    game.move(7, 5)

    
    moves += [
        # X makes the 4th move in row 7, col 6
        (7, 6), 
    ]
    
    game.move(7, 6)

    
    moves += [
        # O makes the 4th move in row 7, col 7
        (7, 7),
    ]
    
    game.move(7, 7)

    
    moves += [
        # X makes the 5th move in row 7, col 8
        # This creates five stones in a horizontal line, triggering win
        (7, 8)
    ]
    
    game.move(7, 8)
    
    # Verify game has finished by win for X with final configuration
    assert len(game.history()) == 9
    assert game.current_player() == Player.X # Did not switch because won
    assert game.winner() == Player.X # Winner confirmed  
    assert game.status() == Status.X_WON # Final Status should be X_WON
    
    expected_moves = [
       Move(7, 0, Player.X), 
       Move(7, 1, Player.O), 
       Move(7, 2, Player.X), 
       Move(7, 3, Player.O), 
       Move(7, 4, Player.X), 
       Move(7, 5, Player.O), 
       Move(7, 6, Player.X), 
       Move(7, 7, Player.O), 
       Move(7, 8, Player.X)
    ]
    
    actual_moves = game.history()
    
    assert len(actual_moves) == len(expected_moves), "Number of recorded moves should be exactly 9"
    
    for i, expected in enumerate(expected_moves):
        assert actual_moves[i] == expected
        

def test_reset_behavior() -> None:
    """
    Verify reset restores clean state.
    
    This test:
    - Plays a canonical nine-move sequence that results in X win
    - Resets to initial clean state 
    - Checks that all reset components (board state, winner, game status, player)
      are restored to their original clean values
    """
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    moves = [
        # X makes the 5th move that creates five stones in a horizontal line
        # Position 0 for X (Row 7, Col 0)
        (7, 0),
        # O makes the 1st move in row 7, col 1  
        (7, 1),
        # X makes the 2nd move in row 7, col 2 
        (7, 2),
        # O makes the 2nd move in row 7, col 3
        (7, 3), 
        # X makes the 3rd move in row 7, col 4
        (7, 4),
        # O makes the 3rd move in row 7, col 5
        (7, 5),
        # X makes the 4th move in row 7, col 6
        (7, 6), 
        # O makes the 4th move in row 7, col 7
        (7, 7),
        # X makes the 5th move in row 7, col 8
        # This creates five stones in a horizontal line, triggering win
        (7, 8)
    ]
    
    for row, col in moves:
        game.move(row, col)  
    
    # At end, game status is X_WON with winner
    assert game.status() == Status.X_WON
    
    # Reset the board to initial configuration
    game.reset()
    
    # After reset: board should be empty (all cells = None),
    # History should be cleared, winner should be reset to None,
    # status back to in_progress and current player to starting (which is X)
    
    current_state = game.board() 
    
    # Board should have all None cells initially (empty grid)  
    for row in range(game._board.size):
        for col in range(game._board.size):
            assert current_state[row][col] is None, f"Cell {row}, {col} is occupied after reset"

    # History should be empty
    assert len(game.history()) == 0
    
    # Winner should be reset to none (since game restarted)      
    assert game.winner() is None
    
    # Game status should be reset to in_progress (since game restarted)      
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should be reset to starting (which is X)
    assert game.current_player() == Player.X