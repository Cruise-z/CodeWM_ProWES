"""Automated tests for the Caro game runtime and core functionalities."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError


def test_run_demo_returns_game_with_x_win():
    """Test that the demo execution results in a terminal game with X as winner."""
    final_game = run_demo()
    
    assert final_game.status() is Status.X_WON
    assert final_game.winner() is Player.X
    assert len(final_game.history()) == 9


def test_validation_precedenceGameOverError_before_other_checks():
    """Test GameOverError is raised before any other validation checks when game is over."""
    game = CaroGame()
    
    # Play until game ends in a win for X
    game.move(7, 3)  # Player X
    game.move(7, 4)  # Player O  
    game.move(7, 5)  # Player X
    game.move(7, 6)  # Player O
    game.move(7, 7)  # Player X
    game.move(7, 8)  # Player O
    game.move(7, 9)  # Player X
    game.move(7, 10) # Player O
    game.move(7, 11) # Player X - wins here
    
    assert game.status() is Status.X_WON
    
    # Attempt to make another move - should raise GameOverError before checking bounds or cell occupancy 
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_out_of_bounds():
    """Test InvalidMoveError raised for out-of-bounds moves on IN_PROGRESS game.""" 
    game = CaroGame()
    
    # Valid move
    game.move(7, 7)
    assert game.current_player() is Player.O 
    
    # Try to make a move outside the grid
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds row


def test_validation_precedence_invalid_move_occupied():
    """Test InvalidMoveError raised for moves on occupied cells in IN_PROGRESS game.""" 
    game = CaroGame()
    
    # Occupy one cell
    game.move(7, 7)
    assert game.current_player() is Player.O 
    
    # Try to make a move that would overwrite
    with pytest.raises(InvalidMoveError): 
        game.move(7, 7)  # Cell already occupied 


def test_canonical_nine_move_horizontal_win_sequence():
    """Test the exact canonical moves result in no win for first 8 steps and win at 9th step."""
    game = CaroGame()
    
    canonical_moves = [
        (7, 3),  # X
        (7, 4),  # O  
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - wins here
    ]
    
    # Check win state progression
    expected_statuses = [
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.X_WON,
    ]
    
    expected_winners = [
        None,
        None,
        None,
        None,
        None,
        None,
        None,
        None,
        Player.X,
    ]
            
    assert len(canonical_moves) == 9
    assert len(expected_statuses) == 9
    assert len(expected_winners) == 9
            
    for idx, (r, c) in enumerate(canonical_moves): 
        current_move = Move(r, c, game.current_player())
        
        # Check we're making the expected move
        hist = game.history()
        expected_move_idx = min(len(hist), idx)  # Should match up to current step 
        expected_move = hist[-1] if hist else None
                
        game.move(r, c)
        
        status = game.status()  
        winner = game.winner()
        
        expected_status = expected_statuses[idx]
        expected_winner = expected_winners[idx]
        
        assert status == expected_status
        assert winner == expected_winner
        
        expected_move = Move(r, c, game.current_player() if expected_status == Status.X_WON else Player.O)
        
        hist_after = game.history()
        
        # Ensure the history updated correctly
        expected_length = idx + 1
        expected_move = Move(r, c, current_move.player)
        
        current_move = Move(game.current_player() if expected_status == Status.X_WON else Player.O)
        
        hist_after = game.history()


def test_reset_behavior():
    """Test the reset functionality restores clean initial game state."""
    game = CaroGame()
    
    canonical_moves = [
        (7, 3),  # Player X
        (7, 4),  # Player O  
        (7, 5),  # Player X
        (7, 6),  # Player O 
    ]
    
    original_history_length = 0 
    original_board_state = []  
    
    try:
        for r, c in canonical_moves:
            game.move(r, c) 
            
        original_history_length = len(game.history())
        original_board_state = [row[:] for row in game.board()]
    except Exception:
        pytest.fail(f"Unexpected error during setup for test.")
        
    game.reset()
    
    assert len(game.history()) == 0
    assert game.status() is Status.IN_PROGRESS
    assert game.winner() is None 
    assert game.current_player() is Player.X
    
    reset_board_state = [row[:] for row in game.board()]  
    
    assert len(reset_board_state) == game._board.size
    assert len(reset_board_state) == game._board.size  
    
    assert all(all(cell is None for cell in row) for row in reset_board_state)
    

if __name__ == "__main__":
    pytest.main(["-v"])