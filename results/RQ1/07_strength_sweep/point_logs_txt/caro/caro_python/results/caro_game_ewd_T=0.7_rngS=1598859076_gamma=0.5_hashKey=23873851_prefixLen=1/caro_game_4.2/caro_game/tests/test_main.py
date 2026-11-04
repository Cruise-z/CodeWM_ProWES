"""Automated tests verifying the Caro game implementation and runtime demo."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    final_game = run_demo()
    
    # Verify the final game state is correct
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify the move history contains exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    
    # Verify the last move was at (7, 8) by Player.X
    last_move = history[-1]
    assert last_move.row == 7
    assert last_move.col == 8
    assert last_move.player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play moves to reach a win state
    game.move(7, 3)  # X
    game.move(7, 4)  # O
    game.move(7, 2)  # X
    game.move(7, 5)  # O
    game.move(7, 1)  # X
    game.move(7, 6)  # O
    game.move(7, 0)  # X
    game.move(7, 7)  # O
    game.move(7, 8)  # X - should be a win
    
    # Verify the game is now in a win state
    assert game.status() == Status.X_WON
    
    # Trying to move should raise GameOverError even if the move is valid
    with pytest.raises(GameOverError):
        game.move(7, 9)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised appropriately."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds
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
    
    # Try to move to occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_win() -> None:
    """Test that canonical nine-move horizontal win works correctly."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves
    moves = [(7, 3), (7, 4), (7, 2), (7, 5), (7, 1), (7, 6), (7, 0), (7, 7)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify no win before ninth move
    assert game.status() == Status.IN_PROGRESS
    
    # Play ninth move that causes win
    game.move(7, 8)  # X
    
    # Verify the win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    

def test_reset_behavior() -> None:
    """Test reset restores the game to pristine initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    game.move(7, 3)  # X
    game.move(7, 4)  # O
    game.move(7, 2)  # X
    
    # Verify non-empty board and history, game in progress, no winner
    assert not game.board()[7][3] is None
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.O
    
    # Reset game
    game.reset()
    
    # Verify board is cleared
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
            
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify state is reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X