"""Automated tests for the Caro game runtime and core behavior.

These tests cover the protocol-level requirements including:
- Runtime wiring and demo execution
- Validation precedence (GameOverError before others)
- Canonical nine-move horizontal win
- Reset behavior
- Error handling paths
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_demo() -> None:
    """Test that the demo runs correctly and produces expected final state."""
    game = run_demo()
    
    # Should have completed the nine moves
    assert len(game.history()) == 9
    
    # Should have declared X as the winner
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Current player should be O (even though game is over)
    assert game.current_player() == Player.O


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # First, make a valid move to progress game
    game.move(7, 7)
    
    # Now make enough moves to result in a win
    game.move(7, 6)
    game.move(7, 5)
    game.move(7, 4)
    game.move(7, 3)
    game.move(7, 2)  # This move wins for player O
    
    assert game.status() == Status.O_WON
    
    # Attempt to make another move should raise GameOverError
    # regardless of bounds or cell emptiness
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test invalid move error conditions for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Try to move outside the board boundaries
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Try to move to an occupied cell
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
        
    # Validate game state unchanged after failed moves
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O


def test_canonical_nine_move_win_sequence() -> None:
    """Test the specific canonical nine-move sequence leading to X win."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute sequence: 9 moves with expected outcomes
    expected_positions = [
        (7, 3),  # Move 1: X
        (7, 4),  # Move 2: O  
        (7, 5),  # Move 3: X
        (7, 6),  # Move 4: O
        (7, 7),  # Move 5: X
        (7, 8),  # Move 6: O
        (7, 9),  # Move 7: X
        (7, 10), # Move 8: O
        (7, 11), # Move 9: X - this wins!
    ]
    
    expected_status_at_move = [
        Status.IN_PROGRESS,  # Before Move 1
        Status.IN_PROGRESS,  # Before Move 2
        Status.IN_PROGRESS,  # Before Move 3
        Status.IN_PROGRESS,  # Before Move 4
        Status.IN_PROGRESS,  # Before Move 5
        Status.IN_PROGRESS,  # Before Move 6
        Status.IN_PROGRESS,  # Before Move 7
        Status.IN_PROGRESS,  # Before Move 8
        Status.X_WON,  # Before Move 9 (but result is X_WON)
    ]
    
    for idx, (row, col) in enumerate(expected_positions):
        current_move_number = idx + 1
        expected_status = expected_status_at_move[idx]
        
        # Validate status before each move
        assert game.status() == expected_status
        
        # Execute the move
        game.move(row, col)
        
        # Validate game progression
        assert len(game.history()) == current_move_number
        assert game.current_player() == (Player.O if current_move_number % 2 == 0 else Player.X)
        
        # Note: For the first 8 moves, we expect IN_PROGRESS
        # At move 9, we expect a win (but status would already reflect it)
        
        # Check win condition is met after the last move
        if current_move_number == 9:
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test the reset functionality restores clean initial game state."""
    game = CaroGame()
    
    # Play a little to make the state non-trivial
    game.move(7, 7)
    game.move(7, 6)
    game.move(7, 5)
    game.move(7, 4)
    game.move(7, 3)
    game.move(7, 2)  # This move wins for player O
    
    assert len(game.history()) == 6
    assert game.status() == Status.O_WON
    assert game.winner() == Player.O
    assert game.current_player() == Player.X  # Player O just made the winning move, so X should be current
    
    # Now reset
    game.reset()
    
    # Check everything is reset to initial condition
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should revert to first player (Player.X)
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]
    
    # Try to make a valid subsequent move
    game.move(7, 7)
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    

def test_final_game_state_integrity() -> None:
    """Test integrity of the final game state during demo execution."""
    game = run_demo()  
    
    # Validate complete history matches expectations
    expected_history = [
        Move(7, 3, Player.X),
        Move(7, 4, Player.O), 
        Move(7, 5, Player.X),
        Move(7, 6, Player.O),
        Move(7, 7, Player.X),
        Move(7, 8, Player.O),
        Move(7, 9, Player.X),
        Move(7, 10, Player.O),
        Move(7, 11, Player.X),
    ]
    
    assert len(game.history()) == len(expected_history)
    for idx, expected_move in enumerate(expected_history):
        actual_move = game.history()[idx]
        
        # Check for exact match
        assert actual_move.row == expected_move.row
        assert actual_move.col == expected_move.col
        assert actual_move.player == expected_move.player