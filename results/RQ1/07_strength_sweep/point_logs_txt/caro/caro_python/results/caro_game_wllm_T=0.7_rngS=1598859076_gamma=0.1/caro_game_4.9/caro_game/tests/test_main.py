"""Test suite for the Caro game main demo and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_demo_runtime_wiring() -> None:
    """Test that the demo runs correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final state is X_WON
    assert game.status() == Status.X_WON
    
    # Verify final board state has X at positions (7,0) through (7,4)
    board_state = game.board()
    
    # Check that X occupies the winning row
    for col in range(5):
        assert board_state[7][col] == Player.X
    
    # Check that O occupies the alternating positions
    for col in range(4):
        assert board_state[6][col] == Player.O
    
    # Verify no other cells are filled in the affected rows
    for row in range(15):
        for col in range(15):
            # Skip the winning row and alternating row
            if row == 7 and col < 5:
                continue
            if row == 6 and col < 4:
                continue
            # Everything else should be None
            assert board_state[row][col] is None


def test_validation_precedence() -> None:
    """Test that validation errors follow strict precedence."""
    game = CaroGame()
    
    # First, try an invalid move to trigger GameOverError
    # Move past end game state by intentionally creating a win
    game.move(0, 0)  # X
    game.move(1, 0)  # O
    game.move(0, 1)  # X
    game.move(1, 1)  # O
    game.move(0, 2)  # X
    game.move(1, 2)  # O
    game.move(0, 3)  # X
    game.move(1, 3)  # O
    game.move(0, 4)  # X - will win now
    
    # At this point, game state should be X_WON
    assert game.status() == Status.X_WON
    
    # Any further move should now raise GameOverError
    with pytest.raises(GameOverError):
        game.move(2, 2)


def test_invalid_moves_during_game() -> None:
    """Test that InvalidMoveError is correctly raised for out-of-bounds and occupied."""
    game = CaroGame()
    
    # Test out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid column
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid column
    
    # Test occupied cell (play once, try again)
    game.move(0, 0)  # X
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Invalid: already taken
    

def test_canonical_horizontal_win_sequence() -> None:
    """Test the canonical horizontal win sequence (nine moves)."""
    game = CaroGame()
    
    # Move sequence that leads directly to horizontal win on the 9th move
    moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X - will win now
    ]
    
    # Move through all but last to confirm no wins yet
    for row, col in moves[:-1]:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Last move should win
    game.move(*moves[-1])
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test reset restores clean state."""
    game = CaroGame()
    
    # Play one move to change the initial state
    game.move(0, 0)  
    
    # Reset the game
    game.reset()
    
    # Reset verifies:
    # - State cleared  
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # - New board state is empty
    board_state = game.board()
    for row in range(len(board_state)):
        for col in range(len(board_state[row])):
            assert board_state[row][col] is None
    
    # - New game respects starting player
    assert game.current_player() == Player.X
    
    # Reset the game again as second confirmation 
    game.move(1, 1)
    game.reset()
    
    # Second assertion
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Second board state check
    board_state = game.board()
    for row in range(len(board_state)):
        for col in range(len(board_state[row])):
            assert board_state[row][col] is None
      
    # Second assertion for the initial starting player check (reset restoring first player)
    assert game.current_player() == Player.X