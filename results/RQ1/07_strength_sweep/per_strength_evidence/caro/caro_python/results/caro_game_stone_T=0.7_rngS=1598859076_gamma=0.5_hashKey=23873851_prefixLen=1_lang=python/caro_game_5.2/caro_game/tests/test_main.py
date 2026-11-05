"""Automated tests for the Caro game implementation.

Verifies core behaviors including:
- Runtime wiring and the canonical nine-move horizontal win
- Validation precedence (GameOverError before other checks)
- InvalidMoveError for out-of-bounds and occupied cells
- Reset behavior restoring clean initial state
- Error paths and GameOverError handling
"""

import pytest

from caro import CaroGame, Player, Status, InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play until game ends
    canonical_moves = [
        (7, 0), (6, 0),
        (7, 1), (6, 1),
        (7, 2), (6, 2),
        (7, 3), (6, 3),
        (7, 4),  # This move should result in X winning
    ]
    for row, col in canonical_moves:
        game.move(row, col)
    
    assert game.status() == Status.X_WON
    
    # Trying to move again should raise GameOverError regardless
    # of coordinates being valid or not
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds (row=-1)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to move out-of-bounds (row=15 on 15x15 board)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Try to move out-of-bounds (col=-1)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    # Try to move out-of-bounds (col=15 on 15x15 board)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Verify state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Play a move to occupy a cell
    game.move(7, 7)
    
    # Try to play on that occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Verify state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win_on_ninth() -> None:
    """Test canonical sequence results in X win specifically on ninth move."""
    game = CaroGame(first_player=Player.X)
    
    canonical_moves = [
        (7, 0),  # X move 1
        (6, 0),  # O move 1
        (7, 1),  # X move 2
        (6, 1),  # O move 2
        (7, 2),  # X move 3
        (6, 2),  # O move 3
        (7, 3),  # X move 4
        (6, 3),  # O move 4
        (7, 4),  # X move 5 - completes five in a row horizontally
    ]
    
    # Check intermediate states
    for i, (row, col) in enumerate(canonical_moves[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
        
    # Last move (7, 4) should result in X win
    game.move(7, 4)
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test reset restores the game to pristine initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    canonical_moves = [
        (7, 0), (6, 0),
        (7, 1), (6, 1),
    ]
    for row, col in canonical_moves:
        game.move(row, col)
    
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 4
    
    # Perform the reset
    game.reset()
    
    # Verify board is cleared
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
            
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player
    
    # Play again after reset
    game.move(0, 0)
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS