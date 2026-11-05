"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win():
    """Test that runtime wiring works and canonical sequence results in X_WIN."""
    # Construct and run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify final board state has winning line
    board_state = final_game.board()
    # Check that the winning row (row 7) has 5 consecutive X's
    winning_row = board_state[7]
    x_stones = [cell for cell in winning_row if cell == Player.X]
    assert len(x_stones) == 5
    
    # Verify final history has exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    
    # Verify final player is O (since X just won)
    assert final_game.current_player() == Player.O


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play until game ends (making 9 moves, which results in a win for X)
    moves = [
        (7, 4), (7, 5), (7, 6), (7, 7), (7, 8),
        (7, 9), (7, 10), (7, 11), (7, 12)
    ]
    for row, col in moves:
        game.move(row, col)
    
    # At this point, game status should be X_WON
    assert game.status() == Status.X_WON
    
    # Any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Reset the game for next test
    game.reset()
    
    # Move past first, which results in a draw (filling whole board)
    second_moves = [
        (5, 5), (5, 6), (5, 7), (5, 8), (5, 9),
        (6, 5), (6, 6), (6, 7), (6, 8), (6, 9),
        (7, 5), (7, 6), (7, 7), (7, 8), (7, 9),
        (8, 5), (8, 6), (8, 7), (8, 8), (8, 9),
        (9, 5), (9, 6), (9, 7), (9, 8), (9, 9),
        (5, 4), (5, 3), (5, 2), (5, 1), (5, 0),
        (6, 4), (6, 3), (6, 2), (6, 1), (6, 0),
        (7, 4), (7, 3), (7, 2), (7, 1), (7, 0),
        (8, 4), (8, 3), (8, 2), (8, 1), (8, 0),
        (9, 4), (9, 3), (9, 2), (9, 1), (9, 0)      
    ]
    
    for row, col in second_moves:
        try:
            game.move(row, col)
        except GameOverError:
            break
        
    # At this point, game status should be DRAW  
    assert game.status() == Status.DRAW
    
    # Any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)        

  
def test_invalid_move_errors():
    """Test that InvalidMoveError is correctly raised for off-board coordinates and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Move is out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)        
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Move is on top of previously placed stone        
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test precise conditions of the canonical nine-move horizontal win logic."""
    game = CaroGame(first_player=Player.X)
    
    # Move sequence that allows us to determine precise conditions
    
    # Move 1: Player X
    game.move(7, 4)
    assert game.current_player() == Player.O  # X goes and returns O turn
    assert game.status() == Status.IN_PROGRESS
    
    # Move 2: Player O
    game.move(7, 5)
    assert game.current_player() == Player.X  # O goes and returns X turn
    assert game.status() == Status.IN_PROGRESS
    
    # Move 3: Player X
    game.move(7, 6)
    assert game.current_player() == Player.O  # X goes and returns O turn
    assert game.status() == Status.IN_PROGRESS
    
    # Move 4: Player O
    game.move(7, 7)
    assert game.current_player() == Player.X  # O goes and returns X turn
    assert game.status() == Status.IN_PROGRESS
    
    # Move 5: Player X
    game.move(7, 8)
    assert game.current_player() == Player.O  # X goes and returns O turn
    assert game.status() == Status.IN_PROGRESS
    
    # Move 6: Player O
    game.move(7, 9)
    assert game.current_player() == Player.X  # O goes and returns X turn
    assert game.status() == Status.IN_PROGRESS
    
    # Move 7: Player X
    game.move(7, 10)
    assert game.current_player() == Player.O  # X goes and returns O turn
    assert game.status() == Status.IN_PROGRESS
    
    # Move 8: Player O
    game.move(7, 11)
    assert game.current_player() == Player.X  # O goes and returns X turn
    assert game.status() == Status.IN_PROGRESS
    
    # Move 9: Player X
    game.move(7, 12)
    assert game.status() == Status.X_WON  # X Wins! Second last to trigger state change
    
    # Additionally verify move number history count of completed sequence is accurate   
    assert len(game.history()) == 9

    
def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Move through several turns
    game.move(7, 4)
    game.move(7, 5)
    game.move(7, 6)
    
    # Reset the game
    game.reset()
    
    # Reset board state should be fully empty and 
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None 
            
    # History should be cleared  
    assert len(game.history()) == 0
    
    # Reset player must match initialization player for the fresh set to first play correctly on restart  
    assert game.current_player() == Player.X
      
    # Reset status
    assert game.status() == Status.IN_PROGRESS
    
    # Reset winner is reset        
    assert game.winner() is None