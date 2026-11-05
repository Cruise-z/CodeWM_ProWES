"""Automated tests for the Caro game main entrypoint and core functionality."""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify the final game state is as expected
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Check that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 8


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play until game ends (win)
    moves = [(7, 3), (7, 4), (7, 2), (7, 5), (7, 1), (7, 6), (7, 0), (7, 7), (7, 8)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is now in a completed state
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # History should not have changed
    assert len(game.history()) == 9


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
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
    
    # Play a valid move
    game.move(7, 7)
    
    # Try to play on occupied cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # History should only contain the one valid move
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win scenario."""
    game = CaroGame(first_player=Player.X)
    
    # Play through the entire sequence
    moves = [
        (7, 3),  # X first
        (7, 4),  # O second
        (7, 2),  # X third
        (7, 5),  # O fourth
        (7, 1),  # X fifth
        (7, 6),  # O sixth
        (7, 0),  # X seventh
        (7, 7),  # O eighth
        (7, 8),  # X ninth - should result in a win
    ]
    
    # Check game state before the final move
    for i, (row, col) in enumerate(moves[:-1]):  # All except the last
        game.move(row, col)
        # Check that game is still in progress
        assert game.status() == Status.IN_PROGRESS
        # Check correct alternation of players
        if i % 2 == 0:  # Even moves (0, 2, 4, 6) - should be X
            assert game.current_player() == Player.O  # Next player
        else:  # Odd moves (1, 3, 5, 7) - should be O
            assert game.current_player() == Player.X  # Next player
        # History should match number of moves played
        assert len(game.history()) == i + 1
        
    # Play the final move that causes a win
    game.move(7, 8)
    
    # Verify the win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that the reset method properly restores the game to its initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves to establish a non-default state
    moves = [(7, 3), (7, 4), (7, 2)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify we're in progress and history has items
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Store current state info
    board_before = game.board()
    history_before = game.history()
    player_before = game.current_player()
    winner_before = game.winner()
    
    # Reset the game
    game.reset()
    
    # Verify state is reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player
    assert game.board() != board_before  # Board should be completely empty
    assert board_before != game.board()  # Confirm it was actually reset
    assert history_before != game.history()  # History should be emptied