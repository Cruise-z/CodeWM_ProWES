"""Automated tests for the Caro game protocol and core behavior.

These tests verify the runtime wiring, validation precedence,
canonical nine-move horizontal win, reset behavior, and error paths
as specified in the design.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected final state."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.O  # Should be O's turn if game ended in X win
    assert len(game.history()) == 9
    # Verify last move was X at (7, 12)
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 12
    assert last_move.player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Play until game ends
    moves = [
        (7, 0),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X
        (7, 9),  # O
        (7, 10), # X
        (7, 11), # O
        (7, 12), # X - wins
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Out-of-bounds moves should raise InvalidMoveError even after game ends
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Occupied cell moves should raise InvalidMoveError even after game ends
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)  # Already occupied by X


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the specific canonical nine-move horizontal win scenario."""
    game = CaroGame()
    
    # Play moves 1-8 (no win)
    moves_no_win = [
        (7, 0),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X
        (7, 9),  # O
        (7, 10), # X
        (7, 11), # O
    ]
    
    for row, col in moves_no_win:
        game.move(row, col)
        
    # Game should still be in progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 8
    
    # Play winning move (7, 12) for X
    game.move(7, 12)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Play some moves to change state
    game.move(7, 0)  # X
    game.move(7, 1)  # O
    
    # Verify game has changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Check that all state is reset properly
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]
    

def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS games."""
    game = CaroGame()
    
    # Out-of-bounds moves should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Play a valid move
    game.move(7, 7)  # X
    
    # Now try to play on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
        
    # Try to play out-of-bounds again (should still raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    # Try to play again with different players in the same cell
    game.move(7, 8)  # O
    
    with pytest.raises(InvalidMoveError):
        game.move(7, 8)
        
    # Game continues with valid moves
    game.move(7, 6)  # X
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3