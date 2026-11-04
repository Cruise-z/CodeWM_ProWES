"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() returns a terminal game with X win after nine moves."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before any other checks."""
    game = CaroGame()
    
    # Make moves to reach a win condition
    game.move(7, 0)
    game.move(6, 0)
    game.move(7, 1)
    game.move(6, 1)
    game.move(7, 2)
    game.move(6, 2)
    game.move(7, 3)
    game.move(6, 3)
    game.move(7, 4)  # This should result in an X win
    
    # Verify game is now in terminal state
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test InvalidMoveError for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Play the first eight moves (no win)
    moves = [
        (7, 0), (6, 0), (7, 1), (6, 1), (7, 2),
        (6, 2), (7, 3), (6, 3)
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Verify no win after eight moves
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Play the ninth move, which should result in a win
    game.move(7, 4)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify last move in history
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 4
    assert last_move.player == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves to change the state
    game.move(7, 7)
    game.move(6, 6)
    
    # Verify non-initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]