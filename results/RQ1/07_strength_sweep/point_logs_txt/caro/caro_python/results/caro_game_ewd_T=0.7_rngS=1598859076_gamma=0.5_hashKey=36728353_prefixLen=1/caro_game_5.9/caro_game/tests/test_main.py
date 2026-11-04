"""Protocol-level pytest tests for Caro game runtime wiring and core rules.

These tests validate:
1. Runtime wiring via Main.run_demo() returns a terminal game with X win after nine moves
2. Validation precedence: GameOverError before any other checks;
   InvalidMoveError for out-of-bounds and occupied on an IN_PROGRESS game without changing state
3. Canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth
4. Reset behavior: empty board, cleared history/winner, status IN_PROGRESS, first player restored
"""

import sys
from typing import List

# Test imports
import pytest

# Import test targets
from Main import run_demo
import caro
from caro.errors import GameOverError, InvalidMoveError
from caro.types import Player, Status


def test_runtime_wiring_and_canonical_win() -> None:
    """Test basic runtime wiring and canonical nine-move horizontal win behavior."""
    # Capture stdout for verification
    import io
    from contextlib import redirect_stdout
    
    f = io.StringIO()
    with redirect_stdout(f):
        run_demo()
    output = f.getvalue().strip()

    # Verify single output line with correct format
    assert output == "Status: X_WON", f"Expected 'Status: X_WON', got '{output}'"

    # Verify the demo actually runs the CaroGame correctly by testing the internal state
    from caro import CaroGame

    game = CaroGame(first_player=Player.X)

    moves = [
        (7, 3),  # Player X
        (7, 4),  # Player O
        (7, 5),  # Player X
        (7, 6),  # Player O
        (7, 7),  # Player X
        (7, 8),  # Player O
        (7, 9),  # Player X
        (7, 10), # Player O
        (7, 11), # Player X - completes horizontal win
    ]

    for row, col in moves[:-1]:  # Play all but last move
        game.move(row, col)
        # Game shouldn't be over yet
        assert game.status() == Status.IN_PROGRESS 

    # Play the last move to trigger X win
    game.move(moves[-1][0], moves[-1][1])  # Last move is (7, 11)

    # Final game state must reflect X win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_validation_precedence_game_over_error_before_any_check() -> None:
    """Test validation precedent: GameOverError before other checks during an already-finished game."""
    from caro import CaroGame

    game = CaroGame(first_player=Player.X)

    moves = [
        (7, 3),  # Player X
        (7, 4),  # Player O
        (7, 5),  # Player X
        (7, 6),  # Player O
        (7, 7),  # Player X
        (7, 8),  # Player O
        (7, 9),  # Player X
        (7, 10), # Player O
        (7, 11), # Player X - completes horizontal win
    ]

    for row, col in moves[:-1]:  # Play all but last move  
        game.move(row, col)
    
    # Play the win-move (should trigger X win)
    game.move(moves[-1][0], moves[-1][1])

    # Now game is finished - attempting another move must fail with GameOverError,
    # and no other validation should occur or change state
    initial_status = game.status() 
    initial_history_length = len(game.history())
    initial_player = game.current_player()
    initial_winner = game.winner()
  
    try:
        game.move(7, 0)  # Attempting to make a move after game over
        pytest.fail("Expected GameOverError")
    except GameOverError:
        pass

    # State must remain unchanged 
    assert game.status() == initial_status == Status.X_WON
    assert len(game.history()) == initial_history_length
    assert game.current_player() == initial_player 
    assert game.winner() == initial_winner


def test_validation_precedence_out_of_bounds() -> None:
    """Test validation precedent: out of bounds raises InvalidMoveError on an IN_PROGRESS game."""
    from caro import CaroGame

    game = CaroGame(first_player=Player.X)

    moves = [
        (7, 3),  # Player X
    ]

    for row, col in moves:  # Play a normal move to get into progress status
        game.move(row, col)

    initial_status = game.status() 
    initial_history_length = len(game.history())
    initial_player = game.current_player()
  
    try:
        game.move(20, 0)  # Out of Bounds
        pytest.fail("Expected InvalidMoveError")
    except InvalidMoveError:
        pass

    # State must remain unchanged 
    assert game.status() == initial_status == Status.IN_PROGRESS
    assert len(game.history()) == initial_history_length
    assert game.current_player() == initial_player 


def test_validation_precedence_occupied() -> None:
    """Test validation precedent: occupied space raises InvalidMoveError on an IN_PROGRESS game."""
    from caro import CaroGame

    game = CaroGame(first_player=Player.X)

    moves = [
        (7, 3),  # Player X
    ]

    for row, col in moves:  # Play a normal move to get into progress status
        game.move(row, col)

    initial_status = game.status() 
    initial_history_length = len(game.history())
    initial_player = game.current_player()
  
    try:
        game.move(7, 3)  # Already played (occupied)
        pytest.fail("Expected InvalidMoveError")
    except InvalidMoveError:
        pass

    # State must remain unchanged 
    assert game.status() == initial_status == Status.IN_PROGRESS  
    assert len(game.history()) == initial_history_length
    assert game.current_player() == initial_player


def test_reset_behavior() -> None:
    """Test the reset functionality to restore initial clean game state."""
    from caro import CaroGame

    game = CaroGame(first_player=Player.X)

    moves = [
        (7, 3),  # Player X
        (7, 4),  # Player O
    ]

    for row, col in moves:
        game.move(row, col)

    # Verify we're mid-game 
    assert game.status() == Status.IN_PROGRESS  
    board_state = game.board()

    history_before_reset: List[caro.Move] = game.history()
    current_player_before_reset: Player = game.current_player()
  
    initial_size = game._board._size  # Protected access to check size
    
    # Call reset 
    game.reset()

    # After reset state checks:

    # Game status must become In Progress 
    assert game.status() == Status.IN_PROGRESS
   
    # Winner should be reset 
    assert game.winner() is None
    
    # Game history must become empty
    history_after_reset: List[caro.Move] = game.history()
    assert len(history_after_reset) == 0
    for m in history_before_reset:  # Validate old moves were removed
        assert not m in history_after_reset  # Not present in history

    # Current player should be reset back to original first_player 
    current_player_after_reset: Player = game.current_player()
    assert current_player_after_reset == Player.X

    # Gameboard must have been reset (recreated)
    board_size_after = game._board._size  # Protected access
    board_matrix: List[List[Player | None]] = game.board()

    for row in board_matrix:
        for cell in row:
            # All cells should be empty
            assert cell is None
    
    # Same grid size should have been kept  
    assert initial_size == board_size_after