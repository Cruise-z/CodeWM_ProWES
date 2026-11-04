"""Automated tests for the Caro game main functionality and core rules."""

import pytest
from typing import Final
from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the runtime wiring works and produces expected canonical win."""
    # Import and run the demo
    final_game = run_demo()
    
    # Assert that the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Assert that the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Assert that the current player is O (since X just won)
    assert final_game.current_player() == Player.O
    
    # Assert that there is a winner
    assert final_game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test that validation precedence is respected: GameOverError before other checks."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Play until X wins
    moves: list[tuple[int, int]] = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X - wins
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # At this point, the game should be over
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 9)
    
    # The game state should be unchanged after GameOverError
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.O
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Out-of-bounds move should raise InvalidMoveError before GameOverError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Make first 8 moves (no win)
    moves_before_ninth: list[tuple[int, int]] = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
    ]
    
    for row, col in moves_before_ninth:
        game.move(row, col)
    
    # The game should still be in progress
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    assert len(game.history()) == 8
    
    # Make the ninth move which should result in X win
    game.move(7, 8)
    
    # The game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert game.current_player() == Player.O  # Should be O's turn even though game is over
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset behavior correctly restores the initial state."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Play a few moves
    game.move(7, 0)
    game.move(7, 1)
    game.move(7, 2)
    
    # Assert that we have moved
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert game.winner() is None
    assert len(game.history()) == 3
    assert game.board()[7][0] == Player.X
    assert game.board()[7][1] == Player.O
    assert game.board()[7][2] is None
    
    # Now reset the game
    game.reset()
    
    # Assert that reset brings back initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Should revert to first player
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.board()[7][0] is None  # Board should be empty
    assert game.board()[7][1] is None
    assert game.board()[7][2] is None