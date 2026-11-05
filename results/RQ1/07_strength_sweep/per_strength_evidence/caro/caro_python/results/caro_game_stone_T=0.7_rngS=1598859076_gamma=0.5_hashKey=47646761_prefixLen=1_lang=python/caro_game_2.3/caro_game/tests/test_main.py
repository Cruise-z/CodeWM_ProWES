"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    game = run_demo()
    
    # Verify the final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the board has the expected configuration for a horizontal win
    board_state = game.board()
    
    # Check that the winning row (row 7) has 5 X's in a horizontal line
    expected_row = [Player.X] * 5
    actual_row = [board_state[7][6], board_state[7][7], board_state[7][8], 
                  board_state[7][9], board_state[7][10]]
    
    assert actual_row == expected_row
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the current player is still X (since game ended)
    assert game.current_player() == Player.X


def test_validation_precedence() -> None:
    """Test that validation precedence is respected: GameOverError before other checks."""
    game = CaroGame()
    
    # Make a few moves to get into a game state
    game.move(7, 6)
    game.move(6, 6)
    
    # Win the game
    game.move(7, 7)
    game.move(6, 7)
    game.move(7, 8)
    game.move(6, 8)
    game.move(7, 9)
    game.move(6, 9)
    game.move(7, 10)  # This should result in X win
    
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError, not InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if we try to move to an invalid location, it should still raise GameOverError
    with pytest.raises(GameOverError):
        game.move(20, 20)  # Out of bounds


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence that creates a horizontal win."""
    game = CaroGame()
    
    # Execute the canonical sequence
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8), 
        (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    
    # Verify no win after first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):  # All but the last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # On 9th move, X should win
    game.move(7, 10)
    
    # Verify win conditions
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset clears the board and resets game state properly."""
    game = CaroGame()
    
    # Perform some moves
    game.move(7, 6)
    game.move(6, 6)
    
    # Reset the game
    game.reset()
    
    # Verify the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify game status is back to IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify winner is None
    assert game.winner() is None
    
    # Verify current player is back to first player (X)
    assert game.current_player() == Player.X


def test_invalid_move_errors() -> None:
    """Test that appropriate InvalidMoveError is raised for invalid moves."""
    game = CaroGame()
    
    # Try to make a move at an out-of-bounds position
    with pytest.raises(InvalidMoveError):
        game.move(20, 20)
    
    # Try to make a move at an already occupied position
    game.move(7, 6)
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)
    
    # Verify game state remains unchanged after InvalidMoveError
    assert game.board()[7][6] == Player.X
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS