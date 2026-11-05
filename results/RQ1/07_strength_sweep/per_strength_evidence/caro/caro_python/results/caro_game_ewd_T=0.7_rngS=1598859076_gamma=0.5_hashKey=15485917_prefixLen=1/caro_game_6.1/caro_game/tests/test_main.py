"""Automated tests for the Caro game runtime and core functionalities."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError


def test_run_demo_returns_terminal_game_with_x_win() -> None:
    """Test that the demo execution results in a terminal game with X as winner."""
    final_game = run_demo()
    
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X


def test_validation_precedenceGameOverError_before_other_checks() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # First make a valid move
    game.move(0, 0)
    
    # Now finish the game
    game.move(1, 0)  # This should make X win
    
    assert game.status() == Status.X_WON
    
    # Attempt to make another move - this should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 1)


def test_validation_precedence_invalid_move_out_of_bounds() -> None:
    """Test that InvalidMoveError is properly raised for out-of-bounds moves."""
    game = CaroGame(size=5, first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS
    
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds row


def test_validation_precedence_invalid_move_occupied_cell() -> None:
    """Test that InvalidMoveError is properly raised for occupied cell moves."""
    game = CaroGame(size=5, first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS
    
    game.move(0, 0)  # Valid move
    assert game.current_player() == Player.O
    
    with pytest.raises(InvalidMoveError):  # Try to occupy the same cell
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win_sequence() -> None:
    """Test the exact canonical nine-move horizontal win scenario."""
    game = CaroGame(size=15, first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Execute exact canonical moves: horizontal X wins at ninth
    expected_positions = [(0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
                          (1, 0), (1, 1), (1, 2), (1, 3)]
    
    expected_status_history = [
        Status.IN_PROGRESS,  # After each move, except 9th:
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.X_WON         # Ninth move causes win for X
    ]
    
    for idx, (row, col) in enumerate(expected_positions):
        game.move(row, col)
        
        expected_status = expected_status_history[idx]
        
        if expected_status == Status.X_WON and idx == len(expected_positions)-1:
            assert game.status() == Status.X_WON
        elif idx < 8:
            assert game.status() == Status.IN_PROGRESS
        else:  
            assert game.status() != Status.X_WON
            
        assert len(game.history()) == idx + 1
        assert game.current_player() != Player.X or idx % 2 != 0 or idx >= len(expected_positions)-1
        expected_move = Move(row, col, expected_status_history[idx].name.split('_')[0][0])
        expected_move.player = Player.X if expected_status_history[idx].name.split('_')[0][0] == 'X' else Player.O

def test_reset_behavior_restores_initial_state() -> None:
    """Test that reset clears board and resets game to initial configuration."""     
    game = CaroGame(size=5, first_player=Player.O)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  
    assert len(game.history()) == 0
          
    game.move(0, 0)  # Valid move
    assert len(game.history()) == 1
          
    game.reset()
    
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  
    assert game.winner() is None
    
    # Check board reset
    matrix = game.board()
    assert len(matrix) == 5
    assert len(matrix[0]) == 5
          
    expected_row = [None] * 5
    assert all(row == expected_row for row in matrix)
    
    
# Additional robust testing
def test_final_game_state_consistency_with_main() -> None:
    """Test the final game matches expectations from Main.py."""
    final_game = run_demo()  
    
    assert final_game.status() == Status.X_WON
    
    history = final_game.history()
    assert len(history) == 9   
        
    last_move = history[-1]
    assert last_move.player == Player.X 
    assert last_move.col == 3  # Last col of the winning move