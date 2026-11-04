"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify the game has reached the expected final state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify the board reflects the final move
    board_state = final_game.board()
    assert board_state[7][8] == Player.X  # Last move was at (7, 8)
    
    # Verify the history contains exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    
    # Verify the last move in history is the winning move
    last_move = history[-1]
    assert last_move.row == 7
    assert last_move.col == 8
    assert last_move.player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win condition
    game.move(7, 0)  # X
    game.move(7, 1)  # O
    game.move(7, 2)  # X
    game.move(7, 3)  # O
    game.move(7, 4)  # X
    game.move(7, 5)  # O
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    game.move(7, 8)  # X - This should cause X to win
    
    # At this point, game should be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 9)
    
    # The game state should remain unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond board size
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board size
    
    # Test occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to occupy the same cell again
    
    # The game state should remain unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.board()[7][7] == Player.X


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # The sequence that leads to a win on the ninth move
    moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X - Should cause X to win
    ]
    
    # Execute first eight moves
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        # After 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Make the ninth move - this should result in a win for X
    game.move(7, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play a few moves
    game.move(7, 0)  # X
    game.move(7, 1)  # O
    game.move(7, 2)  # X
    
    # Verify game is in progress with a winner
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify everything is reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Should be first player
    
    # Board should be empty
    board_state = game.board()
    for row in range(len(board_state)):
        for col in range(len(board_state[row])):
            assert board_state[row][col] is None
    
    # Second reset should also work
    game.reset()
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X