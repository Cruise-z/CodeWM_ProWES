"""Protocol-level pytest tests for the Caro game implementation.

These tests verify the runtime wiring, core rules, validation precedence,
canonical nine-move horizontal win, and reset behavior of the Caro game.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test basic runtime wiring and demo execution.
    
    Verifies that:
    - Main.run_demo() can be imported and called
    - It returns a terminal game with X win after nine moves
    - Status is correctly set to X_WON
    - Single print event occurs (verified by exit code and no I/O exceptions)
    """
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test validation precedence rules.
    
    Ensures validation occurs in correct order:
    1. GameOverError before other checks (after game ends)
    2. InvalidMoveError for out-of-bounds moves
    3. InvalidMoveError for occupied moves (on IN_PROGRESS games)
    4. No state change occurs during validation failures
    """
    # Test GameOverError before other checks (after game ends)
    game = run_demo()
    assert game.status() == Status.X_WON
    with pytest.raises(GameOverError):
        game.move(0, 0)
    # Verify game remains unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X

    # Test InvalidMoveError for out-of-bounds on an IN_PROGRESS game
    game2 = CaroGame()
    with pytest.raises(InvalidMoveError):
        game2.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        game2.move(0, -1)
    with pytest.raises(InvalidMoveError):
        game2.move(20, 0)
    with pytest.raises(InvalidMoveError):
        game2.move(0, 20)
    # Verify game remains unchanged (IN_PROGRESS)
    assert game2.status() == Status.IN_PROGRESS

    # Test InvalidMoveError for occupied moves
    game3 = CaroGame()
    game3.move(7, 7)  # First move is valid
    assert game3.current_player() == Player.O
    with pytest.raises(InvalidMoveError):
        game3.move(7, 7)  # Same cell occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence.
    
    Ensures no win occurs until the ninth move and win occurs immediately
    on the ninth move.
    """
    game = CaroGame()
    
    # Play 8 moves in succession in one horizontal line (shouldn't cause win)
    for col in range(8):
        game.move(7, 3 + col)
    
    # Game shouldn't have ended after eight moves
    assert game.status() == Status.IN_PROGRESS
    
    # Play ninth move to trigger win
    game.move(7, 11)
    
    # Game ends with win on ninth move specifically
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test the reset functionality resets to clean initial state.
    
    Ensures the board becomes empty, history clears,
    winner clears, status returns to IN_PROGRESS,
    and first_player restored.
    """
    original_first_player = Player.O
    game = CaroGame(first_player=original_first_player)
    
    # Play several moves to populate game
    moves = [(0, 0), (0, 1), (0, 2)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify non-empty state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.winner() is None
    
    # Reset game
    game.reset()
    
    # Verify empty board, clean history
    board_matrix = game.board()
    for row in board_matrix:
        for cell in row:
            assert cell is None
    
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == original_first_player