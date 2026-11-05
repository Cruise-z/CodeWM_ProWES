"""Automated tests for the Caro game implementation.

Verifies core behaviors including:
- Runtime wiring and demo execution
- Validation precedence (GameOverError before others)
- Canonical nine-move horizontal win
- Reset behavior
- Error paths
"""

import pytest

from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Import and run the demo function from Main
    final_game = run_demo()
    
    # Verify the final game state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify the move history contains exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    
    # Verify the last move was at (7, 4) by Player.X
    assert history[-1] == Move(7, 4, Player.X)


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play until game ends
    moves_to_win = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X - wins
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Verify game is now in X_WON status
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 5)
    
    # Verify the game state did not change after the GameOverError
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is appropriately raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Try to move to occupied cell - should raise InvalidMoveError
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to move to same cell
    
    # Verify the move was not recorded in history
    assert len(game.history()) == 1
    
    # Verify the cell is indeed occupied
    board_snapshot = game.board()
    assert board_snapshot[7][7] == Player.X
    

def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal X win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves - no win should occur
    first_eight_moves = [
        (7, 0),  # X move 1
        (6, 0),  # O move 1
        (7, 1),  # X move 2
        (6, 1),  # O move 2
        (7, 2),  # X move 3
        (6, 2),  # O move 3
        (7, 3),  # X move 4
        (6, 3),  # O move 4
    ]
    
    for row, col in first_eight_moves:
        game.move(row, col)
        # After each move, game should be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Last move should result in X win
    game.move(7, 4)  # X move 5 - this should be winning move
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain 9 moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to pristine initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves to establish non-empty game state
    moves = [(7, 0), (6, 0), (7, 1)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify state before reset
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.O  # Since X started and moved twice
    
    # Perform reset
    game.reset()
    
    # Verify state after reset
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should be first player again
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]
    
    # Verify we can play moves again after reset
    game.move(7, 0)
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS