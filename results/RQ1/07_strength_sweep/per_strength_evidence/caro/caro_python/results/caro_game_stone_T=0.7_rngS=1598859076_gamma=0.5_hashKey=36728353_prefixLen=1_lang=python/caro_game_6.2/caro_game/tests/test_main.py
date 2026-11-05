""" Automated tests for the Caro game protocol and core functionality.

These tests validate:
- Runtime wiring via Main.run_demo()
- Core rule/engine behaviors:
  * Validation precedence (GameOverError before other checks)
  * InvalidMoveError on out-of-bounds/occupied during IN_PROGRESS
  * Canonical nine-move horizontal win on ninth move
  * Reset behavior restoring clean initial state
- Headless execution without external I/O dependencies
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the demo runs and results in an X win after nine moves."""
    # Import and run the demo
    from Main import run_demo
    
    # Capture output by monkeypatching print
    import io
    import sys
    from contextlib import redirect_stdout
    
    f = io.StringIO()
    with redirect_stdout(f):
        run_demo()
    output = f.getvalue().strip()

    # Verify single output line with correct format
    assert output == "Status: X_WON", f"Expected 'Status: X_WON', got '{output}'"


def test_validation_precedence_game_over_error_before_any_check() -> None:
    """Test that GameOverError is raised before other validation checks if game is finished."""
    game = CaroGame()
    
    # First, win the game
    moves_to_win = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 5),
        (6, 7), (5, 7), (4, 7), (7, 10)
    ]
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Now attempt to make a move - should raise GameOverError before
    # any other validation since game is already over
    with pytest.raises(GameOverError) as exc_info:
        game.move(0, 0)
    
    assert str(exc_info.value) == "Cannot make a move in a finished game."


def test_validation_precedence_invalid_move_error_for_out_of_bounds() -> None:
    """Test InvalidMoveError is correctly raised for out-of-bounds moves in IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Attempt to make an out-of-bounds move
    with pytest.raises(InvalidMoveError) as exc_info:
        game.move(15, 0)  # Beyond board limits (15x15 board)
    
    expected_msg_part = "coordinates are out of bounds"
    assert expected_msg_part in str(exc_info.value)


def test_validation_precedence_invalid_move_error_for_occupied() -> None:
    """Test InvalidMoveError is correctly raised for occupied cell moves in IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Place initial stone
    game.move(7, 7)
    
    # Attempt to place another stone in occupied position
    with pytest.raises(InvalidMoveError) as exc_info:
        game.move(7, 7)
    
    expected_msg_part = "cell is already occupied"
    assert expected_msg_part in str(exc_info.value)


def test_canonical_nine_move_horizontal_win_on_ninth() -> None:
    """Test the precise canonical nine move sequence to trigger X win on ninth move."""
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 5),
        (6, 7), (5, 7), (4, 7), (7, 10)
    ]
    
    game = CaroGame(first_player=Player.X)
    
    # Play all eight moves, ensuring game remains IN_PROGRESS
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # On ninth move, expect victory
    game.move(7, 10)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test the reset functionality properly resets game to clean initial state."""
    original_size = 15
    original_first_player = Player.O
    
    game = CaroGame(size=original_size, first_player=original_first_player)
    
    # Play several moves
    moves = [(0, 0), (1, 1), (2, 2)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify we have history and non-empty board
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.O  # Current player should be second due to turn flip
    
    # Reset
    game.reset()

    # After reset: empty board, clean history, IN_PROGRESS status, first_player restored
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.history() == []
    
    # Verify the board is entirely empty and reset properly
    board_matrix = game.board()
    assert all(cell is None for row in board_matrix for cell in row)
    
    # Verify first_player was restored
    assert game.current_player() == original_first_player

    # Verify the board dimensions are correct
    assert len(board_matrix) == original_size
    assert all(len(row) == original_size for row in board_matrix)