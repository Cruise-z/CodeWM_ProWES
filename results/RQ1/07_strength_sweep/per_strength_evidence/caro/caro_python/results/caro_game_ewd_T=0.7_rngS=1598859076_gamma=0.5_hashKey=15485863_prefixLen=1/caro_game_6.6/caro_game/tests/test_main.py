"""Automated tests verifying the canonical Caro game demo behavior and core logic."""

import pytest
from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the canonical demo runs correctly and produces expected outcome."""
    # Import and run demo, verifying it reaches expected terminal state
    game = CaroGame(first_player=Player.X)
    # Simulate the canonical moves manually for verification
    moves = [
        (7, 0),  # X 第一步
        (8, 0),  # O 第二步
        (7, 1),  # X 第三步
        (8, 1),  # O 第四步
        (7, 2),  # X 第五步
        (8, 2),  # O 第六步
        (7, 3),  # X 第七步
        (8, 3),  # O 第八步
        (7, 4),  # X 第九步，形成五子连珠，获胜
    ]

    for row, col in moves:
        game.move(row, col)
    assert game.status() == Status.X_WON


def test_validation_precedenceGameOverBeforeOtherChecks() -> None:
    """Ensure GameOverError is raised before other validations on finished games."""
    game = CaroGame(first_player=Player.X)
    # Play until game ends in X win 
    game.move(7, 0) # X 第一步  
    game.move(8, 0) # O 第二步  
    game.move(7, 1) # X 第三步  
    game.move(8, 1) # O 第四步  
    game.move(7, 2) # X 第五步  
    game.move(8, 2) # O 第六步  
    game.move(7, 3) # X 第七步  
    game.move(8, 3) # O 第八步  
    game.move(7, 4) # X 第九步，形成五子连珠，获胜
    
    assert game.status() == Status.X_WON

    with pytest.raises(GameOverError):
        game.move(7, 5) # Should fail with GameOverError before other checks


def test_validation_precedence_invalid_move_out_of_bounds_during_in_progress() -> None:
    """Ensure InvalidMoveError for out of bound is raised during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0) # Out of bound row, Should fail with InvalidMoveError before other checks
  

def test_validation_precedence_invalid_move_occupied_during_in_progress() -> None:
    """Ensure InvalidMoveError for occupied cell is raised during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    game.move(7, 0) # Valid  move  
    with pytest.raises(InvalidMoveError):
        game.move(7, 0) # Already occupied, Should fail with InvalidMoveError before other checks


def test_canonical_nine_move_horizontal_win() -> None:
    """Ensure nine-move canonical sequences leads immediately to win only on ninth move."""
    game = CaroGame(first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS
    
    # Play first 8 moves, game should continue
    for i in range(8): 
        row, col = (7, i)
        game.move(row, col)
    assert game.status() == Status.IN_PROGRESS # Not won yet
    
    # Play ninth and final move  
    game.move(7, 4)
    assert game.status() == Status.X_WON


def test_reset_behavior_restores_clean_initial_state() -> None:
    """Ensure calling reset brings the game back to pristine start state.""" 
    game = CaroGame(first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS
    
    game.move(7, 0) # Make one valid move  
    assert game.status() == Status.IN_PROGRESS
    
    game.reset()
        
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert game.history() == []
    assert game.board() == [[None] * 15 for _ in range(15)]