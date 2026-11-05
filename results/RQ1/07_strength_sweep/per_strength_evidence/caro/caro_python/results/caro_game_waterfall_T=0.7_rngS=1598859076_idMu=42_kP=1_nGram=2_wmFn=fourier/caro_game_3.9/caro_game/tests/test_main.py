"""Automated tests for the Caro game main functionality and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Verify runtime wiring and the canonical nine-move horizontal win."""
    final_game = run_demo()
    
    # Check that the game ended with X winning
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly nine moves
    assert len(final_game.history()) == 9
    
    # Check the last move was indeed at (7, 2) by X
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 2
    assert last_move.player == Player.X


def test_validation_precedenceGameOverError() -> None:
    """Verify GameOverError is raised before any other validations when game is over."""
    game = CaroGame(first_player=Player.X)
    
    # Play until game ends in a win
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    game.move(7, 5)  # X
    game.move(7, 8)  # O
    game.move(7, 4)  # X
    game.move(7, 9)  # O
    game.move(7, 3)  # X
    game.move(7, 10) # O
    game.move(7, 2)  # X - win
    
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 1)
    
    # Ensure game state unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_validation_precedence_InvalidMoveError_bounds() -> None:
    """Verify InvalidMoveError for out-of-bounds move on an IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    
    # Try to make a move outside the board boundaries
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid column
    
    # Ensure game remains IN_PROGRESS and no changes
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_validation_precedence_InvalidMoveError_occupied() -> None:
    """Verify InvalidMoveError for occupied cell on an IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    
    # Make a move and then try to override it
    game.move(7, 7)  # X places first stone
    
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to place on occupied cell
    
    # Ensure game unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win() -> None:
    """Verify canonical nine-move sequence results in a horizontal win on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Play first eight moves (no win yet)
    moves = [(7, 6), (7, 7), (7, 5), (7, 8), (7, 4), (7, 9), (7, 3), (7, 10)]
    for row, col in moves:
        game.move(row, col)
        # Check that game continues to be IN_PROGRESS after each move
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move that should cause X to win
    game.move(7, 2)
    # Check the win condition is triggered
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Verify reset behavior clears board and history correctly."""
    game = CaroGame(first_player=Player.X)
    
    # Play a few moves to fill the history
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    
    # Check pre-reset state
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    
    # Reset game
    game.reset()
    
    # Check post-reset state
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    
    # Check board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None