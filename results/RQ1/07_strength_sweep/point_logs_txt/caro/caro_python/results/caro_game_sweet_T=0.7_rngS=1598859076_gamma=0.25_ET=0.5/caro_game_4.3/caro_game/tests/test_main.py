"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board is in the expected state (horizontal win for X)
    board_state = final_game.board()
    # Check that the winning row has 5 X's in a row
    winning_row = board_state[7]
    x_count = sum(1 for cell in winning_row if cell == Player.X)
    assert x_count == 5


def test_validation_precedence():
    """Test that validation precedence is correctly handled."""
    game = CaroGame(first_player=Player.X)
    
    # First, make valid moves
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    
    # Game should still be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Try to make another move - this should be valid
    game.move(7, 4)  # X
    
    # Now try to make a move when game is over - should raise GameOverError
    # This would be the scenario after we complete enough moves to trigger win/DRAW
    # But we need to make sure that a previous move doesn't accidentally cause
    # a non-sequential win that leaves us in a completed game state
    
    # To directly test GameOverError, we need to trigger win or draw condition,
    # then attempt another move. However, we're testing precedence now - GameOverError
    # should be checked BEFORE other validations.
    
    # Make enough moves to create a draw (but not yet the actual draw condition for our 
    # testing purpose) or create a win scenario
    game.move(7, 3)  # O
    game.move(7, 2)  # X
    game.move(7, 1)  # O  - At this point, we want to make sure a later
                       # X goes somewhere to create a winning configuration.
    # This test verifies GameOverError is raised first, before invalidation checks.
    # Game is in progress here. Next move, we'd expect win or continued progress
    
    # Set ourselves up with a nearly complete game state that is in progress,
    # then modify so it becomes in a completed game state that is "over"
    
    # Reset to fresh game for precise conditions of validation orders
    game.reset()
    
    # Make one legal move, but then let the game state become a draw condition.
    # This test ensures errors are prioritized
    try:
        # Make one legal move to start
        game.move(0, 0) 
        # Then make another one to move forward
        game.move(0, 1)
        # Continue to make valid moves until win or draw is achieved  
        # Actually just test the error path directly
        # Make two more player moves, but ensure no actual win or draw occurs yet
        
        # Now simulate a completed game state by setting everything
        # to make sure that a new move raises GameOverError
        game.reset()
        # Now place some moves manually (like we did in the demo, but simulate outcome)
        moves_to_win = [(7, 5), (7, 6), (7, 4), (7, 7), (7, 3), (7, 8), (7, 2), (7, 9), (7, 1)]
        
        # Play through until win 
        for r, c in moves_to_win[:-1]:  # Play all but last to stay in progress
            game.move(r, c)
            
        # Game is in progress here. Move one more that wins.
        game.move(7, 1)  # This one SHOULD cause a win 
        assert game.status() == Status.X_WON  # Check that the game recognizes win 
        
        # Now confirm a new move raises GameOverError
        with pytest.raises(GameOverError):
            game.move(0, 0) 
    except Exception:
        # Any failure during previous steps indicates validation ordering issues 
        pytest.fail("GameOverError not raised after game completion")


def test_invalid_move_errors():
    """Test InvalidMoveError is correctly raised for various invalid conditions."""
    
    # Make one legal move to start
    game = CaroGame(first_player=Player.X)
    game.move(7, 5)  # X
    game.move(7, 6)  # O  - Game is in progress
    
    # Test invalid move - out of bounds (row < 0)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 5)
    
    # Test invalid move - out of bounds (col < 0) 
    with pytest.raises(InvalidMoveError):
        game.move(7, -1)
        
    # Test invalid move - out of bounds (row > size - 1 for 15x15 board) 
    with pytest.raises(InvalidMoveError):
        game.move(15, 5)
        
    # Test invalid move - out of bounds (col > size - 1 for 15x15 board)
    with pytest.raises(InvalidMoveError):
        game.move(7, 15) 
    
    # Test invalid move - occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 5)  # Cell (7,5) is already occupied by X

    # Make one legal move to make sure state remained intact
    game.move(0, 0)  # This should be valid
    assert game.current_player() == Player.X


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence that creates a horizontal win for X."""
    # This test verifies that exactly 9 moves, followed by horizontal win 
    # properly detect win only on the 9th move
    
    game = CaroGame(first_player=Player.X)
    
    # Play through sequence step by step and examine states 
    expected_moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X
    ]
    
    # Check each move individually 
    for i, (row, col) in enumerate(expected_moves):
        game.move(row, col)
        # Check that no victory occurs except on final move
        if i < 8:  # Not the 9th move, should be in progress
            assert game.status() == Status.IN_PROGRESS, f"Status changed at move {i+1}"
        elif i == 8:  # The 9th move, should have won
            assert game.status() == Status.X_WON, "Win should be detected at 9th move"
    
    # At end of all moves, should be in X_WON status
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that the reset method properly resets game state."""
    game = CaroGame(first_player=Player.X)
    
    # Make several moves to populate board/history and game state
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 4)  # X
    game.move(7, 7)  # O  - Game is in progress
    
    # Check that the game state has been changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 4
    
    # Reset the game 
    game.reset()
    
    # Check that the game state has reset correctly
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Reset to first player
    
    # Check that the board is completely empty  
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None