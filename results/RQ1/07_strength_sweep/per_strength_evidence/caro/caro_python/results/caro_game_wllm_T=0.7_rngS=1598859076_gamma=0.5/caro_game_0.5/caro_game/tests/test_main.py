"""Automated tests for the Caro game implementation.

This module verifies the core functionality of the Caro game, including:
- Runtime wiring and demo execution
- Validation precedence
- Canonical nine-move horizontal win
- Reset behavior
- Error handling
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns expected state."""
    # Run the demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board is not empty
    board_state = final_game.board()
    assert any(None in row for row in board_state) is False


def test_validation_precedence():
    """Test that validation precedence is correctly enforced."""
    game = CaroGame()
    
    # First, make a valid move
    game.move(7, 7)
    
    # Try to make another move when game is over (should raise GameOverError)
    # But we need to change the game status to simulate a finished game
    # We'll directly set the status to X_WON to trigger the GameOverError
    game._status = Status.X_WON
    
    with pytest.raises(GameOverError):
        game.move(7, 8)
    
    # Reset the game and try making an invalid move
    game.reset()
    game.move(7, 7)  # Valid move
    
    # Try to move out of bounds (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(15, 7)  # Out of bounds
    
    # Try to move to an occupied cell (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Already occupied


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact canonical nine-move sequence
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - This should result in a win
    ]
    
    # Make first 8 moves, should not win yet
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        # After 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Make the 9th move, should result in a win
    game.move(*moves[-1])  # Last move
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain all 9 moves
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores the game to its initial state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Make several moves to change the game state
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 6)
    
    # Verify game state is changed
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify the game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Verify the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None


def test_game_over_error_raised_after_win():
    """Test that GameOverError is raised after game ends in win."""
    game = CaroGame()
    
    # Execute moves until win
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - Win
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # After win, any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 1)


def test_game_over_error_raised_after_draw():
    """Test that GameOverError is raised after game ends in draw."""
    game = CaroGame()
    
    # Fill the board with alternating moves to create a draw scenario
    # Since we don't have a direct way to force a draw, we just test that
    # if the game is in a non-IN_PROGRESS state, moves raise GameOverError
    
    # Set to draw state manually
    game._status = Status.DRAW
    
    # Any move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 7)