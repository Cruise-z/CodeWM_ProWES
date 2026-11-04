"""Automated tests for the Caro game runtime and core functionalities."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the demo runs correctly and ends with X_WON status."""
    game = run_demo()
    
    # Ensure the final status is X_WON as expected from the canonical sequence
    assert game.status() == Status.X_WON
    
    # Ensure the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Validate each move in the history matches expected positions and players
    expected_moves = [
        (7, 3, Player.X),
        (8, 3, Player.O),
        (7, 4, Player.X),
        (8, 4, Player.O),
        (7, 5, Player.X),
        (8, 5, Player.O),
        (7, 6, Player.X),
        (8, 6, Player.O),
        (7, 7, Player.X),
    ]
    
    for i, (row, col, player) in enumerate(expected_moves):
        move = game.history()[i]
        assert move.row == row
        assert move.col == col
        assert move.player == player


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validation checks."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play until game ends (should win for X)
    moves = [
        (7, 3), (8, 3), (7, 4), (8, 4), 
        (7, 5), (8, 5), (7, 6), (8, 6), 
        (7, 7)
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # At this point, game should be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempt to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 8)
        
    # Ensure the state did not change
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied cells."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Try to make a move outside the board - raises InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Play a valid move first
    game.move(7, 3)
    
    # Try to make the same move again - raises InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 3)
        
    # Ensure the state did not change
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win_sequence() -> None:
    """Test the specific sequence of moves results in a win on the 9th move."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play the first 8 moves - no win should occur
    first_eight_moves = [
        (7, 3), (8, 3), (7, 4), (8, 4), 
        (7, 5), (8, 5), (7, 6), (8, 6)
    ]
    
    for row, col in first_eight_moves:
        game.move(row, col)
        
        # Ensure still in progress
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == 1 + first_eight_moves.index((row, col))
        assert game.current_player() == Player.O if first_eight_moves.index((row, col)) % 2 == 0 else Player.X
    
    # Now make the 9th move which wins
    game.move(7, 7)
    
    # Should have a win for X
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X
    

def test_reset_behavior() -> None:
    """Test the reset functionality brings the game back to initial state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play a few moves
    game.move(7, 3)
    game.move(8, 3)
    game.move(7, 4)
    
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Check it's back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Check board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None