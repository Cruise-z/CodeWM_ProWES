"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game."""
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the board is full (since X wins on 9th move)
    board_state = final_game.board()
    assert all(cell is not None for row in board_state for cell in row)
    
    # Verify the history has exactly 9 moves
    assert len(final_game.history()) == 9

def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other checks."""
    game = CaroGame()
    
    # Play until game ends
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8), (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Creating a new game and playing a few moves
    new_game = CaroGame()
    new_game.move(7, 6)  # Valid move
    
    # Attempting move on occupied cell should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        new_game.move(7, 6)
    
    # Attempting move out of bounds should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        new_game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        new_game.move(15, 0)

def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # These moves form a horizontal line for X, ending on (7, 10)
    moves = [
        (7, 6),  # X
        (6, 6),  # O
        (7, 7),  # X
        (6, 7),  # O
        (7, 8),  # X
        (6, 8),  # O
        (7, 9),  # X
        (6, 9),  # O
        (7, 10)  # X - should win
    ]
    
    # Play first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # Game should still be in progress after 8 moves
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play the 9th move which should result in a win
    game.move(7, 10)
    
    # Verify the win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X

def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    original_game = CaroGame(first_player=Player.O)
    
    # Play a few moves to change state
    original_game.move(7, 6)
    original_game.move(6, 6)
    
    # Reset the game
    original_game.reset()
    
    # After reset, state should match initial state
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert original_game.current_player() == Player.O  # First player should be restored
    assert len(original_game.history()) == 0  # History should be empty
    
    # Board should be empty
    board_state = original_game.board()
    assert all(cell is None for row in board_state for cell in row)
    
    # Next move should be valid
    original_game.move(7, 6)
    assert original_game.board()[7][6] == Player.O