"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that runtime wiring works correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify final winner is Player.X
    assert game.winner() == Player.X
    
    # Verify 9 moves have been made
    assert len(game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert game.history()[-1].player == Player.X


def test_validation_precedence() -> None:
    """Test that validation precedence is correctly enforced."""
    game = CaroGame()
    
    # First, make a valid move to put X in play
    game.move(7, 5)
    
    # Attempting to move when game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 6)
    
    # Reset the game for next test
    game.reset()
    
    # Move past first turn to put both players in play
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    
    # Move out of bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 5)  # Invalid row
    
    # Move to occupied cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 5)  # Occupied by X


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence that results in a horizontal win for X."""
    game = CaroGame()
    
    # Move positions: (row, col)
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X
    ]
    
    # Play first eight moves, expecting no wins
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Play ninth (and winning) move
    game.move(7, 1)
    
    # Game should now be in X_WON state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Move history should contain all nine moves
    assert len(game.history()) == 9
    
    # Last move should be (7, 1) by X
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 1
    assert last_move.player == Player.X


def test_reset_behavior() -> None:
    """Test reset restores clean state."""
    game = CaroGame()
    
    # Make some moves to change game state
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 4)  # X
    game.move(7, 7)  # O
    game.move(7, 3)  # X
    game.move(7, 8)  # O
    game.move(7, 2)  # X
    game.move(7, 9)  # O
    game.move(7, 1)  # X
    assert game.status() == Status.X_WON
    
    # Reset the game
    game.reset()
    
    # Reset board state
    board_state = game.board()
    
    # Grid should contain all None values
    assert all(cell is None for row in board_state for cell in row)
    
    # Reset history
    assert len(game.history()) == 0
    
    # Reset current player to first player
    assert game.current_player() == Player.X
    
    # Reset status
    assert game.status() == Status.IN_PROGRESS
    
    # Reset winner
    assert game.winner() is None