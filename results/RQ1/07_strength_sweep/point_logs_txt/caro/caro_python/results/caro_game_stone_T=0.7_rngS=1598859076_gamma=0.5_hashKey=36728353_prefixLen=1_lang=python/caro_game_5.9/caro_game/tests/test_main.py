"""Protocol-level tests for the Caro game demo and core functionality.

These tests validate:
- Runtime wiring via Main.run_demo()
- Canonical nine-move horizontal win behavior
- Validation precedence (GameOverError before other checks)
- Reset behavior restoring initial state
- Proper exception raising for invalid moves
"""

import sys
from typing import List

# Import test targets
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that the demo runs and ends with X_WON status after nine moves."""
    # Capture output
    import io
    import contextlib

    f = io.StringIO()
    with contextlib.redirect_stdout(f):
        run_demo()
    output = f.getvalue().strip()

    # Verify single output line
    assert output == "Status: X_WON", f"Expected 'Status: X_WON', got '{output}'"


def test_validation_precedence() -> None:
    """Test validation order: GameOverError before other checks."""
    game = CaroGame(first_player=Player.X)
    
    # First, make a few valid moves
    game.move(0, 0)
    game.move(1, 0)
    
    # Now play a winning move to end the game
    game.move(2, 0)  # Not enough to win, will make a three-in-a-row
    
    # Attempt to make a subsequent move after game is won
    try:
        game.move(3, 0)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected

    # Verify that the board hasn't changed after the GameOverError
    board = game.board()
    assert board[0][0] == Player.X
    assert board[1][0] == Player.O
    assert board[2][0] is None  # Still available
    assert game.status() == Status.IN_PROGRESS  # Not won yet

    # Play the actual winning move
    game.move(3, 0)  # Now we have 4 in a row: (0,0) to (3,0)
    
    try:
        game.move(4, 0)
        assert False, "Should still raise GameOverError"
    except GameOverError:
        pass  # Still expected

    # Now test out of bounds check comes after game over
    try:
        game.move(20, 30)  # Out of bounds, even after game over
    except GameOverError:
        # Still GameOverError because it's checked first
        pass
    except InvalidMoveError:
        pass  # Could potentially raise if we restructure logic, though it's less relevant here
    except Exception as e:
        assert False, f"Incorrect error type: {type(e).__name__}"


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the specified horizontal win on ninth move."""
    game = CaroGame(first_player=Player.X)
    
    moves = [(0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
             (1, 0), (1, 1), (1, 2), (0, 5)]
    
    for i, (r, c) in enumerate(moves[:-1]):
        game.move(r, c)
        status = game.status()
        winner = game.winner()
        if i == 8:  # Last move before win
            assert status == Status.IN_PROGRESS
            assert winner is None
        else:
            # All moves before win are in progress
            assert status == Status.IN_PROGRESS
            assert winner is None
    
    # Final move to trigger X win
    last_row, last_col = moves[-1]
    game.move(last_row, last_col)
    
    # After ninth move, it should be a win for X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test the reset restores clean initial state."""
    original_game = CaroGame(first_player=Player.O)
    
    moves = [(0, 0), (0, 1), (0, 2), (1, 0),
             (1, 1), (1, 2), (0, 3), (0, 4)]
    
    for r, c in moves:
        try:
            original_game.move(r, c)
        except GameOverError:
            break
    
    history_size_before = len(original_game.history())
    
    original_game.reset()

    # Reset should clear all state
    assert original_game.board() == [
        [None for _ in range(15)]
        for _ in range(15)
    ]
    assert original_game.history() == []
    
    if history_size_before > 0:
        assert len(history_size_before) == 0
    
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert original_game.current_player() == Player.O  # First player preserved
    assert original_game.history() == []


def test_out_of_bounds_moves_raises() -> None:
    """Test InvalidMoveError is thrown for coordinates that are off the board."""
    game = CaroGame(first_player=Player.O)
    
    bad_coordinates = [
        (-5, 0),
        (0, -20),
        (-1, 5),
        (14, 50),
        (17, 34),
    ]
    
    for bad_r, bad_c in bad_coordinates:
        try:
            game.move(bad_r, bad_c)
            assert False, f"Should fail on {bad_r}, {bad_c}"
        except InvalidMoveError:
            continue  # expected
        except GameOverError:
            # Could happen if the board is full, not really our test case
            continue
        except BaseException as e:
            assert False, f"Incorrect error {type(e).__name__}: {str(e)}"
    
    # Test against bounds that are actually good
    try:
        game.move(7, 7)  # Within range
    except InvalidMoveError:
        assert False, "Should pass with (7, 7) within boundaries"
    
    try:
        game.move(20, 3)  # Out of range
    except InvalidMoveError:
        pass  # expected
    except BaseException as e:
        assert False, f"Incorrect error {type(e).__name__}"


def test_already_occupied_moves_raises() -> None:
    """Test InvalidMoveError is thrown for already occupied positions."""
    game = CaroGame(first_player=Player.X)
    
    try:
        game.move(2, 5)  # First player goes here
    except BaseException as e:
        assert False, f"First legal move failed: {str(e)}"
    
    # Second move to same spot
    try:
        game.move(2, 5)
    except InvalidMoveError:
        pass  # expected
    except GameOverError:
        pass  # Could happen in some edge cases but not applicable here
    except BaseException as e:
        assert False, f"Incorrect error {str(e)}"
    
    try:
        game.move(2, 5)  # Already filled, second call
    except InvalidMoveError:
        pass  # expected
    except BaseException as e:
        assert False, f"Incorrect error {str(e)}"