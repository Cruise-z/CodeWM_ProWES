"""Protocol-level pytest verifying runtime wiring and core rules.

Tests cover:
- Runtime wiring: import Main and caro; construct and run demo; assert final status
- Validation precedence: GameOverError before other checks; InvalidMoveError cases
- Canonical nine-move horizontal win: ninth move triggers win
- Reset behavior: restores clean initial state
"""

import sys
from typing import Any, cast

# Test imports
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test basic runtime wiring: import and demo execution."""
    # Capture print output
    import io
    from contextlib import redirect_stdout
    
    f = io.StringIO()
    with redirect_stdout(f):
        run_demo()
    output = f.getvalue().strip()

    # Verify single output line
    assert output == "Status: X_WON", f"Expected 'Status: X_WON', got '{output}'"


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play four moves to fill first row
    moves = [(0, 0), (0, 1), (0, 2), (0, 3)]
    for row, col in moves:
        game.move(row, col)
    
    # Game should be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Attempting move after game over should raise GameOverError
    try:
        game.move(0, 4)  # Won game
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected

    # But we can still check that prior moves were applied
    assert len(game.history()) == 4
    assert game.history()[0].player == Player.X
    assert game.history()[0].row == 0 and game.history()[0].col == 0
    assert game.history()[1].player == Player.O
    assert game.history()[1].row == 0 and game.history()[1].col == 1
    assert game.history()[2].player == Player.X
    assert game.history()[2].row == 0 and game.history()[2].col == 2
    assert game.history()[3].player == Player.O
    assert game.history()[3].row == 0 and game.history()[3].col == 3

def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal win on ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Play 8 moves (0,0) through (0,7) - no wins yet
    moves = [(0, i) for i in range(8)]
    for row, col in moves:
        game.move(row, col)
    
    # After eighth move, still in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Ninth move (0,8) completes horizontal win for X
    game.move(0, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify move history
    history = game.history()
    assert len(history) == 9
    assert history[-1].player == Player.X
    assert history[-1].row == 0 and history[-1].col == 8
    
    # Verify final board (should show 9 X in first row)
    board = game.board()
    assert all(board[0][i] == Player.X for i in range(9))
    assert all(board[0][j] is None for j in range(9, 15))  # rest empty


def test_reset_behavior() -> None:
    """Test reset restores clean initial state."""
    original_game = CaroGame(first_player=Player.O)
    
    # Play several moves to get into non-trivial state
    moves = [(0, 0), (0, 1), (1, 0)]  # Three moves
    for row, col in moves:
        original_game.move(row, col)
    
    # Verify non-empty history and non-initial board
    assert len(original_game.history()) == 3
    assert original_game.current_player() == Player.O
    assert original_game.status() == Status.IN_PROGRESS  # Still in progress after O's move
    
    # Reset
    original_game.reset()
    
    # State should be restored
    assert len(original_game.history()) == 0
    assert original_game.current_player() == Player.O  # First player
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    
    # Reset should create fresh board
    board = original_game.board()
    assert all(cell is None for row in board for cell in row)
    
    # Play fresh sequence after reset
    original_game.move(0, 0)
    assert len(original_game.history()) == 1
    assert original_game.history()[0].player == Player.O
    assert original_game.history()[0].row == 0 and original_game.history()[0].col == 0
    assert original_game.current_player() == Player.X  # Next player


def test_out_of_bounds_move_invalid() -> None:
    """Test InvalidMoveError on move with out of bounds."""
    game = CaroGame()
    
    # Out of bounds moves should raise exception
    try:
        game.move(-1, 0)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass
    
    try:
        game.move(15, 0)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass

    try:
        game.move(0, -1)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass

    try:
        game.move(0, 15)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass

def test_occupied_position_move_invalid() -> None:
    """Test InvalidMoveError on move to occupied position."""
    game = CaroGame()
    
    # Occupy some positions
    game.move(3, 3)
    try:
        game.move(3, 3)  # Already played
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass

def test_move_on_completed_game_fails() -> None:
    """Test trying to make move after game already over."""
    game = CaroGame()
    
    # Win game with moves (0,0) through (0,4)
    win_moves = [(0, i) for i in range(5)]
    for row, col in win_moves:
        game.move(row, col)
    
    # Game should be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    try:
        game.move(2, 2)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # expected