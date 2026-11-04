"""Automated tests for the Caro game main demo and core functionality."""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_demo_runtime_wiring():
    """Test that the demo runs correctly and ends with X_WON status."""
    # Run the demo
    final_game = run_demo()
    
    # Verify final game state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    # Create a game and end it
    game = CaroGame()
    # Make 9 moves to get to a win state (horizontal line of 5 for X)
    moves = [
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
        (7, 5), (7, 6), (7, 7), (7, 8)
    ]
    for row, col in moves:
        game.move(row, col)
        
    # Try to make another move after the game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised correctly for out-of-bounds and occupied cells."""
    # Create a game
    game = CaroGame()
    
    # Try to make an out-of-bounds move - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid col
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col
        
    # Try to make a move on an occupied cell - should raise InvalidMoveError
    # Make one valid move to get started
    game.move(0, 0)  # Valid first move
    # Now try to move to the same cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_win():
    """Test that the canonical nine-move horizontal win occurs on the ninth move."""
    # Create a game
    game = CaroGame()
    
    # Make 8 moves that shouldn't result in a win
    moves = [
        (7, 0),  # Player X
        (7, 1),  # Player O
        (7, 2),  # Player X
        (7, 3),  # Player O
        (7, 4),  # Player X
        (7, 5),  # Player O
        (7, 6),  # Player X
        (7, 7),  # Player O
    ]
    
    # After 8 moves, game should still be in progress
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Check status after each move
        assert game.status() == Status.IN_PROGRESS
        
    # The ninth move should result in a win for X
    # (7, 8) is the last move in the canonical win sequence, forming line of 5
    game.move(7, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    

def test_reset_behavior():
    """Test that reset restores a clean initial game state."""
    # Create and play a game
    game = CaroGame()
    moves = [
        (7, 0),  # Player X
        (7, 1),  # Player O
        (7, 2),  # Player X
        (7, 3),  # Player O
        (7, 4),  # Player X
        (7, 5),  # Player O
        (7, 6),  # Player X
        (7, 7),  # Player O
        (7, 8),  # Player X (wins horizontally)
    ]
    for row, col in moves:
        game.move(row, col)
        
    # Verify final game is won with X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    assert game.current_player() == Player.O  # O was the last player to move but the game is finished so this could vary - let's just make sure it's set to the original player after reset
    
    # Reset the game
    game.reset()
    
    # Check reset values
    assert game.status() == Status.IN_PROGRESS  # Reset game should start fresh
    assert game.winner() is None  # Winner should be None after reset
    assert len(game.history()) == 0  # Clear move history
    assert game.current_player() == Player.X  # First player should be X again
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]  # Empty board