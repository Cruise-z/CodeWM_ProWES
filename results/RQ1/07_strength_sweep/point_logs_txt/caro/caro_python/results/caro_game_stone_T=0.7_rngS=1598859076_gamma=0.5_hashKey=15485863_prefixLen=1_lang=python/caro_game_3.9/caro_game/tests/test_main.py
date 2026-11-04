"""Automated tests for the Caro game main functionality and core rules."""

import pytest
from typing import Final

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the runtime wiring works and produces expected canonical win."""
    # Import and run the demo
    final_game = run_demo()
    
    # Assert the final status is X_WON as expected from the canonical moves
    assert final_game.status() == Status.X_WON
    
    # Assert that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move in history was by Player X at (7, 11)
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 11


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and win it
    game = CaroGame(first_player=Player.X)
    moves_to_win = [
        (7, 7),  # X
        (7, 6),  # O
        (7, 8),  # X
        (7, 5),  # O
        (7, 9),  # X
        (7, 4),  # O
        (7, 10), # X
        (7, 3),  # O
        (7, 11), # X - win
    ]
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # History should be unchanged (still 9 moves)
    assert len(game.history()) == 9
    
    # Board and status should reflect win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test move on occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Invalid - occupied
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)  # Invalid - occupied if previous moves affect this
    
    
def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence produces a horizontal win on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # These are the exact moves from the canonical sequence
    moves = [
        (7, 7),  # X first move
        (7, 6),  # O second move
        (7, 8),  # X third move
        (7, 5),  # O fourth move
        (7, 9),  # X fifth move
        (7, 4),  # O sixth move
        (7, 10), # X seventh move
        (7, 3),  # O eighth move
        (7, 11), # X ninth move - horizontal win
    ]
    
    # Play first 8 moves, checking game remains in progress
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Make the ninth and final move - this should result in X win
    game.move(7, 11)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # The history should contain exactly these moves
    expected_history: Final[list[Move]] = [
        Move(7, 7, Player.X),
        Move(7, 6, Player.O),
        Move(7, 8, Player.X),
        Move(7, 5, Player.O),
        Move(7, 9, Player.X),
        Move(7, 4, Player.O),
        Move(7, 10, Player.X),
        Move(7, 3, Player.O),
        Move(7, 11, Player.X),
    ]
    actual_history = game.history()
    assert len(actual_history) == len(expected_history)
    for i, (expected_move, actual_move) in enumerate(zip(expected_history, actual_history)):
        assert expected_move == actual_move


def test_reset_behavior() -> None:
    """Test that reset brings the game back to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Play a few moves
    game.move(7, 7)
    game.move(7, 6)
    game.move(7, 8)
    
    # Reset the game
    game.reset()
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # History should be empty
    assert len(game.history()) == 0
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Winner should be None
    assert game.winner() is None
    
    # Current player should be first player (Player.X)
    assert game.current_player() == Player.X
    
    # The game should be playable again
    game.move(7, 7)  # Should work fine
    assert game.status() == Status.IN_PROGRESS
    assert game.history()[0].player == Player.X
    assert game.history()[0].row == 7
    assert game.history()[0].col == 7