"""Test cases for the Caro game main demo and core functionality."""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify all moves in the history
    expected_moves = [
        Move(7, 6, Player.X),
        Move(8, 6, Player.O),
        Move(7, 7, Player.X),
        Move(8, 7, Player.O),
        Move(7, 8, Player.X),
        Move(8, 8, Player.O),
        Move(7, 9, Player.X),
        Move(8, 9, Player.O),
        Move(7, 10, Player.X)
    ]
    assert game.history() == expected_moves
    
    # Verify current player is still X (won game doesn't change player)
    assert game.current_player() == Player.X
    
    # Verify winner is Player.X
    assert game.winner() == Player.X
    
    # Verify board content reflects moves
    board = game.board()
    assert board[7][6] == Player.X
    assert board[8][6] == Player.O
    assert board[7][10] == Player.X


def test_validation_precedence() -> None:
    """Test that move validation respects the specified precedence."""
    game = CaroGame(first_player=Player.X)
    
    # Make one valid move
    game.move(7, 7)
    
    # Test GameOverError is raised immediately if trying to play after game ends
    game.move(7, 8)  # Should make game win
    assert game.status() == Status.X_WON
    
    with pytest.raises(GameOverError):
        game.move(7, 9)
    
    # Reset to test InvalidMoveError precedence
    game.reset()
    
    # Test InvalidMoveError for out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test InvalidMoveError for occupied cell
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Assert state remains unchanged after InvalidMoveErrors
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Should have switched
    assert game.history() == [Move(7, 7, Player.X)]
    
    
def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence results in an X win only on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Define canonical moves
    moves = [
        (7, 6), (8, 6), (7, 7), (8, 7), (7, 8), 
        (8, 8), (7, 9), (8, 9), (7, 10)
    ]
    
    # Play first eight moves
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        
        # Assert no win after first 8 moves
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
    # Play ninth and final move
    game.move(7, 10)
    
    # Assert win occurs only on ninth move
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    
def test_reset_behavior() -> None:
    """Test that reset brings the game back to initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves
    game.move(7, 7)
    game.move(8, 7)
    game.move(7, 8)
    
    # Reset game
    game.reset()
    
    # Assert board is cleared
    board = game.board()
    for row in range(len(board)):
        for col in range(len(board[row])):
            assert board[row][col] is None
            
    # Assert history is cleared
    assert game.history() == []
    
    # Assert no winner
    assert game.winner() is None
    
    # Assert correct initial game status
    assert game.status() == Status.IN_PROGRESS
    
    # Assert initial current player restored
    assert game.current_player() == Player.X
    
    # Assert initial board size maintained
    assert game._board.size == 15  # Size from constructor