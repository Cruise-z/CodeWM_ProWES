"""Protocol-level pytest verifying runtime wiring and core rules."""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test basic runtime wiring: import works, demo runs, returns correct terminal state."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play until win
    moves = [
        (7, 5), (6, 5), (7, 6), (6, 6), (7, 7), 
        (6, 7), (7, 8), (6, 8), (7, 9)
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Game should be over now
    assert game.status() == Status.X_WON
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_moves_during_game() -> None:
    """Test InvalidMoveError for out-of-bounds and occupied positions during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Occupied cell
    game.move(7, 5)  # First move OK
    with pytest.raises(InvalidMoveError):
        game.move(7, 5)  # Try to overwrite


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves
    moves = [
        (7, 5), (6, 5), (7, 6), (6, 6), (7, 7), 
        (6, 7), (7, 8), (6, 8)
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Should not have won yet
        assert game.status() == Status.IN_PROGRESS
    
    # Ninth move completes horizontal win for X
    game.move(7, 9)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test reset restores clean initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    moves = [
        (7, 5), (6, 5), (7, 6), (6, 6), (7, 7), 
        (6, 7), (7, 8), (6, 8), (7, 9)
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is won
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    
    # Reset
    game.reset()
    
    # State should be clean
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None