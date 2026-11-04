"""Test cases for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by X
    assert final_game.history()[-1].player == Player.X
    
    # Verify current player is still X (since game ended)
    assert final_game.current_player() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to get to a win state
    game.move(7, 0)
    game.move(7, 1)
    game.move(7, 2)
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 7)
    game.move(7, 8)  # This should cause a win for X
    
    # Verify game is now in X_WON state
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 9)
    
    # Verify game state hasn't changed
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is properly raised for various invalid conditions."""
    game = CaroGame()
    
    # Out-of-bounds move should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Try to make a move on an occupied cell should raise InvalidMoveError
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
        
    # Verify game state remains unchanged after invalid moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.history()[0].player == Player.X


def test_canonical_nine_move_horizontal_win():
    """Test the specific canonical nine-move sequence results in a horizontal win."""
    # Start fresh game
    game = CaroGame()
    
    # Perform the exact sequence from Main.py
    # 1st move: X at (7, 0)
    game.move(7, 0)
    # 2nd move: O at (7, 1)
    game.move(7, 1)
    # 3rd move: X at (7, 2)
    game.move(7, 2)
    # 4th move: O at (7, 3)
    game.move(7, 3)
    # 5th move: X at (7, 4)
    game.move(7, 4)
    # 6th move: O at (7, 5)
    game.move(7, 5)
    # 7th move: X at (7, 6)
    game.move(7, 6)
    # 8th move: O at (7, 7)
    game.move(7, 7)
    # 9th move: X at (7, 8) -> win!
    game.move(7, 8)
    
    # Verify game has ended in a win for X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify exactly nine moves were made
    assert len(game.history()) == 9
    
    # Verify move history reflects the correct sequence
    expected_moves = [
        (7, 0, Player.X),
        (7, 1, Player.O),
        (7, 2, Player.X),
        (7, 3, Player.O),
        (7, 4, Player.X),
        (7, 5, Player.O),
        (7, 6, Player.X),
        (7, 7, Player.O),
        (7, 8, Player.X),
    ]
    
    for i, (row, col, player) in enumerate(expected_moves):
        assert game.history()[i].row == row
        assert game.history()[i].col == col
        assert game.history()[i].player == player


def test_reset_behavior():
    """Test that reset restores the game to initial clean state."""
    # Start with a game and play some moves
    game = CaroGame()
    
    # Perform a few moves to make the game non-empty
    game.move(7, 0)
    game.move(7, 1)
    game.move(7, 2)
    
    # Verify game is in progress with history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # X went first, so O should be next
    
    # Reset the game
    game.reset()
    
    # Verify game is now back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should revert to first player
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify we can perform moves again
    game.move(7, 7)
    assert len(game.history()) == 1
    assert game.history()[0].player == Player.X
    assert game.history()[0].row == 7
    assert game.history()[0].col == 7