"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected result."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the moves match the expected sequence
    expected_moves = [
        Move(7, 6, Player.X),
        Move(6, 6, Player.O),
        Move(7, 7, Player.X),
        Move(6, 7, Player.O),
        Move(7, 8, Player.X),
        Move(6, 8, Player.O),
        Move(7, 9, Player.X),
        Move(6, 9, Player.O),
        Move(7, 10, Player.X),
    ]
    
    assert final_game.history() == expected_moves
    
    # Verify the board reflects the final state
    board_state = final_game.board()
    assert board_state[7][6] == Player.X
    assert board_state[7][7] == Player.X
    assert board_state[7][8] == Player.X
    assert board_state[7][9] == Player.X
    assert board_state[7][10] == Player.X


def test_validation_precedence():
    """Test that validation precedence is properly enforced."""
    game = CaroGame()
    
    # First, make some valid moves
    game.move(7, 6)  # X
    game.move(6, 6)  # O
    
    # Try to make a move when game is already over (should raise GameOverError)
    # We need to make a winning move to end the game
    game.move(7, 7)  # X
    game.move(6, 7)  # O
    game.move(7, 8)  # X
    game.move(6, 8)  # O
    game.move(7, 9)  # X
    game.move(6, 9)  # O
    game.move(7, 10)  # X - this should win for X
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 11)
    
    # Make sure state hasn't changed
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised appropriately."""
    game = CaroGame()
    
    # Try to make a move outside the board (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to make a move outside the board (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Try to make a move outside the board (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    # Try to make a move outside the board (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Make a valid first move
    game.move(7, 6)  # X
    
    # Try to make the same move again (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)
    
    # Make a valid second move
    game.move(6, 6)  # O
    
    # Make sure state hasn't changed due to failed moves
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move horizontal win works correctly."""
    game = CaroGame()
    
    # Play the first 8 moves, should not result in a win
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8), 
        (6, 8), (7, 9), (6, 9)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should still be in progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 8
    
    # Now make the 9th move which should create a horizontal win for X
    game.move(7, 10)  # X
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that the reset method properly resets the game state."""
    game = CaroGame()
    
    # Make several moves to change the game state
    game.move(7, 6)  # X
    game.move(6, 6)  # O
    game.move(7, 7)  # X
    
    # Verify the game has moved
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # After reset, the game should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # The board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Make a new move to ensure the game still works after reset
    game.move(7, 7)  # X
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1