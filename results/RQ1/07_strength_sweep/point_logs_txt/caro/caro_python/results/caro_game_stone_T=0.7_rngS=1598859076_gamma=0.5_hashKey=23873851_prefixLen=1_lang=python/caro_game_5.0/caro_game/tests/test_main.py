"""Automated tests for the Caro game implementation.

Verifies core behaviors including:
- Runtime wiring and the canonical demo sequence
- Validation precedence (GameOverError before others)
- Canonical nine-move horizontal win
- Reset behavior
- Error paths
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo works correctly and produces expected outcome."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9
    assert final_game.current_player() == Player.O  # Should be O's turn, but game ended


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation on finished game."""
    game = run_demo()  # This should result in X_WON
    assert game.status() == Status.X_WON

    # Trying to move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds (negative)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to move out-of-bounds (too large)
    with pytest.raises(InvalidMoveError):
        game.move(20, 0)
    
    # Try to move out-of-bounds (negative column)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    # Try to move out-of-bounds (too large column)
    with pytest.raises(InvalidMoveError):
        game.move(0, 20)


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cell moves on IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    
    # Occupy a cell
    game.move(7, 7)
    
    # Try to move to that occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal X win scenario."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence: horizontal line from (7,0) to (7,4) 
    # This should be valid moves for 0-7, then 7,4 should be winning
    assert game.status() == Status.IN_PROGRESS

    # Play first 8 moves (no win expected)
    seq = [(7, 0), (6, 0), (7, 1), (6, 1), (7, 2), (6, 2), (7, 3), (6, 3)]  # 8 moves
    for r, c in seq:
        game.move(r, c)
        assert game.status() == Status.IN_PROGRESS

    # Play the 9th move at (7, 4) which should give the horizontal 5-in-a-row for X
    game.move(7, 4)
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(game.history()) == 9

    # Check all the recorded moves
    expected_history = [
        Move(7, 0, Player.X),
        Move(6, 0, Player.O),
        Move(7, 1, Player.X),
        Move(6, 1, Player.O),
        Move(7, 2, Player.X),
        Move(6, 2, Player.O),
        Move(7, 3, Player.X),
        Move(6, 3, Player.O),
        Move(7, 4, Player.X),
    ]
    assert game.history() == expected_history

  
def test_reset_behavior() -> None:
    """Test reset restores the game to a clean initial state."""
    # Start with a game
    game = CaroGame(first_player=Player.X)
    
    # Play some moves to get it into an intermediate state
    game.move(7, 7)
    
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.board()[7][7] == Player.X
    
    # Call reset
    game.reset()

    # Check all properties match initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]
    
    # Try to play another move
    game.move(5, 5)
    
    assert len(game.history()) == 1
    assert game.board()[5][5] == Player.X