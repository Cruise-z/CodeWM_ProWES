"""
Tests for the Caro game's Main.py module and its core functionalities.

This file contains pytest tests that verify:
- Runtime wiring: Main.py correctly constructs and runs the demo
- Canonical nine-move sequence: Achieves X Win after exactly nine moves
- Validation precedence: GameOverError raised before other checks
- Invalid move detection: Out-of-bounds and occupied cells properly rejected
- Reset functionality: Game properly resets to initial state
- Error paths: Appropriate exceptions for invalid conditions
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_run_demo_returns_correct_final_state() -> None:
    """Test that run_demo correctly executes nine moves and ends with X_WON."""
    # Act
    demo_game = run_demo()
    
    # Assert
    assert demo_game.status() == Status.X_WON
    assert demo_game.current_player() == Player.O  # Player O should have last move
    assert len(demo_game.history()) == 9  # Nine moves recorded


def test_validation_precedenceGameOverError_before_other_checks() -> None:
    """Test that GameOverError is raised before any other validation checks if game is over."""
    # Arrange
    game = run_demo()  # Ends with X_WON
    
    # Act & Assert
    with pytest.raises(GameOverError):
        game.move(1, 1)  # Should raise before even checking bounds


def test_validation_precedence_InvalidMoveError_out_of_bounds() -> None:
    """Test that InvalidMoveError is properly raised for out-of-bounds move on an IN_PROGRESS game.""" 
    # Arrange
    game = CaroGame()
    
    # Act & Assert
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds row
        
    with pytest.raises(InvalidMoveError): 
        game.move(15, 0)  # Out of bounds row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Out of bounds col
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds col

    # Verify game state hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    

def test_validation_precedence_InvalidMoveError_on_occupied_cell() -> None:
    """Test that InvalidMoveError is properly raised for occupied cells during IN_PROGRESS."""
    # Arrange
    game = CaroGame()
    
    # Act & Assert
    # Make first move to put a piece on board
    game.move(0, 0)  # X at (0, 0)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    
    # Try to make a move on an already occupied space
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Same position, should fail
    
    # Verify game state hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1  # Still just one move
    assert game.current_player() == Player.O  # Player O should now go


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the specific nine move sequence leads to X_WIN only at ninth move.
    
    Verifies the sequence:
    Moves 1-8: No winner
    Moves 1-8: X places three stones in row 0: (0, 0),(0, 1),(0, 2) 
               Y places one stone in row 0: (0, 5)
    Moves 9: X places fifth stone at (0, 4) forming a horizontal win
    """   
    # Arrange
    # Start with empty game
    game = CaroGame()
     
    # These 9 moves represent our canonical sequence
    move_sequence = [
        (0, 0),  # X
        (0, 5),  # O 
        (0, 1),  # X
        (0, 6),  # O
        (0, 2),  # X
        (0, 7),  # O
        (0, 3),  # X
        (0, 8),  # O
        (0, 4),  # X - completes five in row (0, 0)-(0, 4), win for X
    ]
        
    # Act & Assert - check state progression
    for idx, (row, col) in enumerate(move_sequence):
        # Check game isn't won yet
        if idx < 8:  # Not yet the ninth move
            assert game.status() == Status.IN_PROGRESS
        
            # Try to make each move in the sequence
            try:
                game.move(row, col)
                
            except GameOverError:
                pytest.fail(f"Avoided GameOverError at step {idx + 1}")
            except InvalidMoveError:
                if game.status() == Status.IN_PROGRESS:
                    pytest.fail(f"Avoided Invalid Move at step {idx + 1}") 
                else:
                    pytest.fail(f"Illegal Game Over at step {idx + 1}") 
            
            expected_moves = idx + 1
            assert len(game.history()) == expected_moves
            assert game.status() == Status.IN_PROGRESS
            
        elif idx == 8:  # Ninth and last move
            try:
                game.move(0, 4)  # Final X move to win
            except GameOverError:
                pytest.fail("Unexpected Game Over at final step")

            expected_moves = 9
            assert len(game.history()) == expected_moves
            assert game.status() == Status.X_WON  # Final result


def test_game_reset() -> None:
    """Test that reset brings the board to clean, initial state.""" 
    # Arrange
    original_game = run_demo()  # Get a fully concluded game 
    
    # Act
    original_game.reset()

    # Assert
    # Board state
    empty_snapshot = [[None for _ in range(15)] for _ in range(15)]
    assert original_game.board() == empty_snapshot
    assert not original_game.board()[0][1]  # Just sanity check it looks empty  

    # Player tracking
    assert original_game.current_player() == Player.X  # Back to X first
    
    # Turn status
    assert original_game.status() == Status.IN_PROGRESS
    
    # Winner state
    assert original_game.winner() is None
    
    # History cleared
    assert len(original_game.history()) == 0

    # Can play further after reset
    original_game.move(5, 5)  # Simple move
    assert len(original_game.history()) == 1
    assert not original_game.board()[0][5]  # Confirm not at (0, 5)
    assert original_game.board()[5][5] == Player.X  # Confirm at (5, 5)
    assert not original_game.board()[0][1]  # Confirm (0, 1) still empty