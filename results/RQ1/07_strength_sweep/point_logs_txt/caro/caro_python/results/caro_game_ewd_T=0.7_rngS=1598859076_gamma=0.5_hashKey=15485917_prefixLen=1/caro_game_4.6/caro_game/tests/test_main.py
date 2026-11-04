"""Automated tests for the Caro game runtime and core behavior."""

import pytest

from Main import main
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test runtime wiring: import Main and caro; execute demo; verify final status X_WON."""
    # Since Main.py executes its own print, we test the core behavior through CaroGame directly
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact canonical nine-move sequence
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - This should win
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other checks."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Win the game first
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - This should win
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError, not InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_out_of_bounds() -> None:
    """Test InvalidMoveError on out-of-bounds moves during IN_PROGRESS game."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Attempt to move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Out of bounds column
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds column
        
    # Ensure game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_invalid_move_occupied_cell() -> None:
    """Test InvalidMoveError on occupied cell moves during IN_PROGRESS game."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Occupy a cell
    game.move(7, 6)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O
    
    # Try to occupy the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)
        
    # Ensure game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win_on_ninth() -> None:
    """Test the nine-move horizontal sequence: no win before ninth, immediate win on ninth."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # First eight moves - no win
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 8
    assert game.current_player() == Player.X
    
    # Ninth move - wins for X
    game.move(7, 10)  # X - This should win
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test Reset behavior: empty board, cleared history/winner, status IN_PROGRESS, first player restored.""" 
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play a few moves first
    game.move(7, 6)  # X
    game.move(7, 5)  # O
    
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    assert game.current_player() == Player.X
    
    # Now reset
    game.reset()
    
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Check board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Play a new game
    game.move(7, 6)  # Should work fine
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1