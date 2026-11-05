"""Test suite for the Caro game main demo execution and core functionality.

This module contains headless and deterministic tests verifying:
- Runtime wiring via Main.run_demo() behavior
- Validation precedence rules (GameOverError before others)
- Canonical nine-move horizontal win logic
- Reset behavior correctness
- Proper error signaling for invalid actions
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_demo_runtime_wiring():
    """Verify that run_demo constructs a game and completes the canonical sequence."""
    # Act
    final_game = run_demo()
    
    # Assert: Game reached X_WON status after nine moves
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9
    assert final_game.current_player() == Player.O  # Next player should be O (but game is won)


def test_validation_precedence_gameover_error():
    """Verify GameOverError is raised before any other checks for completed games."""
    # Setup: Complete a game to reach end state (win)
    game = CaroGame(size=15, first_player=Player.X)
    moves = [
        (7, 3),
        (7, 4),
        (7, 5),
        (7, 6),
        (7, 7),
        (7, 8),
        (7, 9),
        (7, 10),
        (7, 11)  # Player X wins here, game ends
    ]
    for row, col in moves:
        game.move(row, col)
        
    # Verify: Game has finished
    assert game.status() == Status.X_WON

    # Act & Assert: Attempting move raises GameOverError before any position checks
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_bounds():
    """Verify InvalidMoveError is raised on out-of-bound moves regardless of state."""
    # Setup: In_progress game
    game = CaroGame(size=15, first_player=Player.X)
    # Game not started, not ended, still in progress

    # Act and Assert: Attempt out-of-bound moves raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        # These are clearly Out of Bounds (row/col too large)
        game.move(-1, 7) 

    with pytest.raises(InvalidMoveError):
        # These are clearly Out of Bounds (row/col too large)
        game.move(16, 7) 

    with pytest.raises(InvalidMoveError):
        # These are clearly Out of Bounds (row/col too large)
        game.move(10, 16) 

    with pytest.raises(InvalidMoveError):
        # These are clearly Out of Bounds (row/col too small) 
        game.move(-5, 7)

    # Ensure board and state remains pristine
    assert game.board()[0][0] is None  # No changes made to board
    assert game.status() == Status.IN_PROGRESS  # Still IN_PROGRESS state unchanged
   

def test_validation_precedence_invalid_occupied():
    """Verify InvalidMoveError is raised on attempts to play in an occupied space during IN_PROGRESS."""
    # Setup: In_progress game
    game = CaroGame(size=15, first_player=Player.X)
    # Make one initial move
    game.move(0, 0) 
    
    # Act and Assert: Attempt playing in that cell raises InvalidMoveError
    with pytest.raises(InvalidMoveError):
        # Try to overwrite the already-played (0,0) position (occupied by X)
        game.move(0, 0) 
        
     # Ensure board and state remains pristine
    assert game.board()[0][0] is Player.X  # The cell is still X
    assert game.current_player() is Player.O   # Current player should still be O (after X moved)
    assert game.status() is Status.IN_PROGRESS  # Game still in progress
  

def test_canonical_nine_moves_horizontal_win():
    """Verify that playing the canonical nine moves results in an X horizontal win exactly on the 9th move."""
    # Setup: Start fresh
    game = CaroGame(size=15, first_player=Player.X)
    assert game.status() is Status.IN_PROGRESS  # Confirm game has just begun
    
    # Sequence: Play first 8 moves; no win expected yet.
    moves = [
        (7, 3),
        (7, 4),
        (7, 5),
        (7, 6),
        (7, 7),
        (7, 8),  # After this, game is still in Progress (no win!)
        (7, 9),
        (7, 10)   # After this, still in progress
    ]
    # Apply moves to board
    for i, move in enumerate(moves, 1):
        row, col = move
        # Check game is still progressing normally  
        assert game.current_player() is Player.X  # Starts with X
        assert game.board()[row][col] is None  # Cell must be empty
        # Make move
        game.move(row, col)
        # Check game is still in progress
        assert game.status() is Status.IN_PROGRESS  # Still IN_PROGRESS after first 8 moves

    # Now play the 9th move: this SHOULD cause a win!
    last_move = (7, 11) 
    row, col = last_move

    # Before this move: check player X is still current
    assert game.current_player() is Player.X
    # Before this move: check the cell is still unocupied 
    assert game.board()[row][col] is None  
    # Make 9th move
    game.move(row, col)
    # After 9th move: check victory condition is TRUE
    assert game.status() is Status.X_WON   # Game status should now indicate X Win
  

def test_reset_behavior():
    """Verify that resetting the game restores it to its clean initial state."""
    # Setup: Run a game (simulate some playing)
    game = CaroGame(size=15, first_player=Player.X)
    moves = [
        (7, 3),
        (7, 4),
        (7, 5),
        (7, 6)
    ]
    # Apply several moves to build up history / board
    for i, move in enumerate(moves, 1):
        row, col = move
        assert game.current_player() is Player.X  # Starts with X
        assert game.board()[0][0] is None  # Cell must be empty
        # Make move
        game.move(row, col)
        # Check game is still in progress
        assert game.status() is Status.IN_PROGRESS  # Still IN_PROGRESS after first 8 moves

    # Verify state reflects some game in progress
    assert game.current_player() is Player.O   # Players swapped
    assert len(game.history()) == 4           # 4 Moves recorded
    assert game.board()[moves[-1][0]][moves[-1][1]] is Player.X  # The last move is on board
  

    # Act
    # Reset the game
    game.reset()
  

    # Assert: Clean State restored
    assert game.board()[0][0] is None  # All empty after reset (0,0 position checked specifically for clarity)
    assert game.current_player() is Player.X  # First Player restored
    assert game.status() is Status.IN_PROGRESS  # Game in progress again
    assert game.winner() is None  # No victor
    assert len(game.history()) == 0   # No historical record after reset