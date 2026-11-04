""" Automated tests for the Caro game main module and runtime behavior.

These tests validate the core functionality of the Caro game implementation,
including runtime wiring, validation precedence, canonical nine-move win behavior,
and reset functionality. All tests are deterministic and headless.
"""

import sys
from typing import List

from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that the demo runs correctly and ends with X_WON status."""
    # Capture stdout
    import io
    from contextlib import redirect_stdout
    
    f = io.StringIO()
    with redirect_stdout(f):
        result = run_demo()
    output = f.getvalue().strip()

    # Verify the output is as expected
    assert output == "Status: X_WON", f"Expected 'Status: X_WON', got '{output}'"

    # Verify that run_demo returned None (as per design)
    assert result is None, f"run_demo should return None, got {result}"


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other checks."""
    game = CaroGame(first_player=Player.X)
    
    # First, play moves until game is won
    moves = [
        (7, 5), (7, 6), (7, 7), (7, 8),
        (7, 9), (7, 4), (7, 3), (7, 2), (7, 1)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should be won now
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError, not InvalidMoveError
    try:
        game.move(0, 0)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected
    except InvalidMoveError:
        assert False, "GameOverError should be raised before InvalidMoveError"
    
    # Attempting to make a move on an occupied cell when game is over should also raise GameOverError
    try:
        game.move(7, 5)  # Already occupied
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected

def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win behavior."""
    game = CaroGame(first_player=Player.X)
    
    # Play the first eight moves without a win
    moves = [
        (7, 5), (7, 6), (7, 7), (7, 8),
        (7, 9), (7, 4), (7, 3), (7, 2)
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # After eight moves, there shouldn't be a winner yet
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Now make the ninth move to trigger X win
    game.move(7, 1)
    
    # Game status should be X_WON
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the last move in history
    history = game.history()
    assert len(history) == 9
    assert history[-1].player == Player.X
    assert history[-1].row == 7
    assert history[-1].col == 1

    
def test_reset_behavior() -> None:
    """Test the reset functionality to restore initial clean game state."""
    initial_size = 15
    initial_first_player = Player.X
    
    original_game = CaroGame(size=initial_size, first_player=initial_first_player)
    
    # Play a few moves
    moves = [(0, 0), (1, 1), (2, 2)]
    for row, col in moves:
        original_game.move(row, col)
    
    # Verify we're not in initial state
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.current_player() == Player.O  # First player was X, played 3 times = O's turn
    assert len(original_game.history()) == 3
    
    # Reset
    original_game.reset()
    
    # State should be restored
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.current_player() == initial_first_player
    assert original_game.winner() is None
    assert len(original_game.history()) == 0
    assert original_game.board() == [
        [None for _ in range(initial_size)] for _ in range(initial_size)
    ]

def test_out_of_bounds_move() -> None:
    """Test InvalidMoveError is raised for out of bounds moves in IN_PROGRESS games."""
    game = CaroGame()
    
    # These are invalid bounds for a 15x15 board
    invalid_moves = [
        (-1, 0),
        (0, -1),
        (15, 0),
        (0, 15),
        (16, 0),
        (0, 16)
    ]
    
    for row, col in invalid_moves:
        try:
            game.move(row, col)
            assert False, f"Should have failed for position ({row}, {col})"
        except InvalidMoveError:
            pass  # Ok
        except GameOverError:
            assert False, f"Should not raise GameOverError for ({row}, {col}), game not ended yet" 

def test_occupied_cell_move() -> None:
    """Test InvalidMoveError is raised for occupied cell moves in IN_PROGRESS games."""
    game = CaroGame()
    
    # Occupy some positions
    initial_positions = [(0, 0), (1, 1), (2, 2)]
    for row, col in initial_positions:
        game.move(row, col)
    
    # Now try to place on those positions
    for row, col in initial_positions:
        try:
            game.move(row, col)
            assert False, f"Should fail for occupied position ({row}, {col}) on an IN_PROGRESS game"
        except InvalidMoveError:
            pass  # Ok
        except GameOverError:
            assert False, f"Should not raise GameOverError for ({row}, {col}) on an IN_PROGRESS game"

def test_initial_empty_state() -> None:
    """Test the board starts empty and state is correctly set at start."""
    size = 15
    game = CaroGame(size=size)
    
    board = game.board()
    assert len(board) == size
    for row in board:
        assert len(row) == size
        for cell in row:
            assert cell is None
    
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0