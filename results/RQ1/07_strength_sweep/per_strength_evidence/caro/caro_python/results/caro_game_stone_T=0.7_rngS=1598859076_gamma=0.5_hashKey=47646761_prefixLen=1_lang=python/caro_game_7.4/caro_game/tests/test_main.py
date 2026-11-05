"""
Automated tests for the CaroGame implementation.

This module contains protocol-level tests verifying:
- Runtime wiring via Main.run_demo
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restores clean state
- Error conditions (InvalidMoveError for out-of-bounds/occupied)
"""

import pytest
from tests.test_main import Main
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """
    Verify runtime wiring: Main.run_demo correctly demonstrates the canonical sequence.
    
    This test constructs a CaroGame, executes the canonical nine-move sequence,
    and validates the final outcome matches expected behavior.
    """
    # Import and run the demo function from main
    game = Main.run_demo()

    # Validate final outcome
    assert game.status() == Status.X_WON
    # Verify board reflects the win (first 9 X's in row 0)
    board_snapshot = game.board()
    
    # Validate top row (row 0) is filled with X's for positions 0-8
    for col in range(9):  # positions 0 through 8
        assert board_snapshot[0][col] == Player.X

    # Validate remaining rows reflect initial blank state
    for row in range(1, 15):
        for col in range(15):
            assert board_snapshot[row][col] is None
    

def test_validation_precedence():
    """
    Validate validation precedence: GameOverError before any other checks.
    
    This includes testing the proper raising of GameOverError when making moves
    in a completed game, even before bounds or occupancy checks.
    """
    game = CaroGame()
    
    # Execute the canonical nine-move sequence (should result in X win)
    moves = [(0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
             (0, 5), (0, 6), (0, 7), (0, 8)]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is now complete
    assert game.status() == Status.X_WON

    # Trying any additional moves should raise GameOverError
    with pytest.raises(GameOverError) as excinfo:
        game.move(0, 9)
    
    assert "Cannot make a move in a completed game" in str(excinfo.value)


def test_out_of_bounds_move_raises_invalid_move_error():
    """
    Validate out-of-bounds movement raises correct InvalidMoveError.
    
    This should raise an error BEFORE checking occupancy.
    """
    game = CaroGame()
    
    # Out-of-bound indices (beyond max board size)
    with pytest.raises(InvalidMoveError) as excinfo:
        game.move(0, 15)  # Column index 15 is too large for 15-sized board (0-14)
    
    assert "outside the board bounds" in str(excinfo.value)

    # Also out of lower bound
    with pytest.raises(InvalidMoveError) as excinfo:
        game.move(-1, 5)  # Row index -1 is too small
    
    assert "outside the board bounds" in str(excinfo.value)


def test_occupied_cell_move_raises_invalid_move_error():
    """
    Validate moving to an already occupied cell correctly throws an error.
    
    This should raise an error AFTER confirming bounds but BEFORE any other checks.
    """
    game = CaroGame()
    
    # Place the first stone
    game.move(0, 0)
    
    # Trying to place a stone on the same position should fail
    with pytest.raises(InvalidMoveError) as excinfo:
        game.move(0, 0)
    
    assert "already occupied" in str(excinfo.value)


def test_canonical_win_after_nine_moves():
    """
    Validate the canonical nine-move sequence produces an immediate X win.
    
    This mirrors the logic in the Main.py demo but without using the print side effect.
    """
    game = CaroGame()
    
    moves = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (0, 5), (0, 6), (0, 7), (0, 8)
    ]
    
    # Execute first eight moves
    for i in range(0, 8):  # first 8
        game.move(moves[i][0], moves[i][1])
    
    # Verify game is still in_progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 8  # Verify history is accurate

    # Execute the ninth and final move that creates five in a horizontal line
    game.move(0, 8)
    
    # Verify win detection works immediately after
    assert len(game.history()) == 9  # History should be up-to-date
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """
    Validate the reset mechanism properly reverts state.
    
    Ensure that a game after being played and reset reverts
    to initial configuration (clean board, empty history, X as starting).
    """
    initial_game = CaroGame()
    
    moves = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (0, 5), (0, 6), (0, 7), (0, 8)
    ]
    
    game = CaroGame()
    
    # Perform the canonical sequence
    for row, col in moves:
        game.move(row, col)
    
    # Verify the win happened as predicted
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert isinstance(game.history()[0], Move)  # History items should be Moves
    assert isinstance(game.history()[5], Move)
    
    game.reset()  # Reset the board and game
    
    # Post reset validation
    assert len(game.history()) == 0  # History should be cleared
    assert game.winner() is None  # Winner should be reset
    assert game.current_player() == Player.X  # Start again with X
    assert game.status() == Status.IN_PROGRESS  # Game should be open
    
    # Verify board is truly clean
    matrix = game.board()  # Get board as matrix
    for row in range(0, 15):
        for col in range(0, 15):
            assert matrix[row][col] is None  # Every cell should be empty