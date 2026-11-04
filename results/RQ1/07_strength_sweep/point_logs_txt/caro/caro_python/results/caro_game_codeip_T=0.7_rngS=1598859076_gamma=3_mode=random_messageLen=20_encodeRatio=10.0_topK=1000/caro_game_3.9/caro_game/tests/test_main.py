"""Automated tests for the Caro game main demo and core functionality."""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_demo_runtime_wiring():
    """Test that the demo runs correctly and reaches X_WON status."""
    # Run the demo and verify final state
    final_game = run_demo()
    
    # Verify final game status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the move history has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move in history is X at (7, 8)
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 8


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations when game is over."""
    # Create a game and make moves to reach X_WON status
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
    
    # Make all the winning moves
    for row, col in moves:
        game.move(row, col)
        
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors_during_gameplay():
    """Test that InvalidMoveError is raised correctly for out-of-bounds and occupied cells."""
    # Create a new game
    game = CaroGame()
    
    # Try to make an invalid move out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid col
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row (assuming 15x15 board)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col (assuming 15x15 board)
        
    # Make a valid move
    game.move(0, 0)  # Valid move
        
    # Try to make another move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Cell already occupied


def test_canonical_nine_move_horizontal_win():
    """Verify that the canonical nine-move sequence results in an X horizontal win only on the ninth move."""
    # Create a new game
    game = CaroGame()
    
    # Sequence that forms a horizontal line of X stones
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
    
    # After 8 moves, game should still be in progress
    for i in range(8):
        row, col = moves[i]
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # After 9 moves, X should win due to 5 consecutive stones
    row, col = moves[8]
    game.move(row, col)
    assert game.status() == Status.X_WON
    

def test_reset_behavior():
    """Verify that reset restores game to clean initial state."""
    # Create and play a game to change its state
    game = CaroGame()
    
    # Make some moves to change board and status
    moves = [
        (7, 0),  # Player X
        (7, 1),  # Player O
        (7, 2),  # Player X
        (7, 3),  # Player O
        (7, 4),  # Player X
    ]
    
    # Make partial sequence for testing
    for row, col in moves:
        game.move(row, col)
        
    # Verify state has changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 5
    assert game.current_player() == Player.O  # O's turn after 5 moves
    
    # Reset the game
    game.reset()
    
    # Verify reset restored clean initial state  
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # First player restored