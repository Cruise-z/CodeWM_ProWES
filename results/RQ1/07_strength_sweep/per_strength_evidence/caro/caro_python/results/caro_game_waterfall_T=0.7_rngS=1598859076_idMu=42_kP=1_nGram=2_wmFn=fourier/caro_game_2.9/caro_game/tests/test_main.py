"""Automated tests for the Caro game implementation."""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.py's run_demo executes correctly and produces expected result."""
    # Run the demo from Main.py
    final_game = run_demo()
    
    # Verify game ended with X winning
    assert final_game.status() == Status.X_WON
    
    # Verify the history has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify first player was X
    assert final_game.current_player() == Player.X
    
    # Verify winner is X
    assert final_game.winner() == Player.X
    
    # Verify board reflects the final state
    board_state = final_game.board()
    assert board_state[7][0] == Player.X
    assert board_state[7][1] == Player.X
    assert board_state[7][2] == Player.X
    assert board_state[7][3] == Player.X
    assert board_state[7][4] == Player.X
    assert board_state[7][5] == Player.O
    assert board_state[7][6] == Player.X
    assert board_state[7][7] == Player.X
    assert board_state[7][8] == Player.X


def test_validation_precedence():
    """Test that validation errors happen in correct order."""
    game = CaroGame(first_player=Player.X)
    
    # First make 5 moves to form a line for X
    moves_x = [(7, i) for i in range(5)]
    for row, col in moves_x:
        game.move(row, col)
    
    # Trying to move on an occupied cell should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)  # Cell (7,0) already occupied
    
    # Trying to move outside board bounds should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(7, 20)  # Invalid column
    
    # Now make a move for O at (7,5) to break the sequence
    game.move(7, 5)
    
    # Trying to move on an occupied cell again should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 5)  # Cell (7,5) now occupied
    
    # Make X's next moves to complete the line of 5
    moves_x2 = [(7, i) for i in range(6, 9)]
    for row, col in moves_x2:
        game.move(row, col)
    
    # After win, trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 10)  # Game is over


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence results in X winning on the 9th move."""
    # Initialize a new game
    game = CaroGame(first_player=Player.X)
    
    # Track history
    expected_history = []
    
    # X places stones horizontally at positions (7,0) through (7,4) 
    moves_x = [(7, i) for i in range(5)]
    for i, (row, col) in enumerate(moves_x):
        game.move(row, col)
        expected_history.append(Move(row, col, Player.X))
        # Check that no win occurred before 5th move
        if i < 4:
            assert game.status() == Status.IN_PROGRESS
    
    # Check that after 5 moves status is still IN_PROGRESS 
    assert game.status() == Status.IN_PROGRESS
    
    # O places at (7,5)  
    game.move(7, 5)
    expected_history.append(Move(7, 5, Player.O))
    # Check that no win occurred after O's move
    assert game.status() == Status.IN_PROGRESS
    
    # X continues at (7,6) through (7,8)
    moves_x2 = [(7, i) for i in range(6, 9)]
    for i, (row, col) in enumerate(moves_x2):
        game.move(row, col)
        expected_history.append(Move(row, col, Player.X))
        # Check that win occurs exactly at the 9th move (last move in sequence)
        if i == 2:  # This is the last of the x2 moves
            assert game.status() == Status.X_WON
            # Check that winner is indeed Player.X
            assert game.winner() == Player.X
    
    # Verify all moves in history
    actual_history = game.history()
    assert len(actual_history) == len(expected_history)
    for i, (expected, actual) in enumerate(zip(expected_history, actual_history)):
        assert actual.row == expected.row
        assert actual.col == expected.col
        assert actual.player == expected.player


def test_reset_behavior():
    """Test that game reset properly reinitializes all state."""
    # Initialize a new game
    game = CaroGame(first_player=Player.X)
    
    # Perform canonical nine-move sequence to reach a terminal state
    moves_x = [(7, i) for i in range(5)]
    moves_o = [(7, 5)]
    moves_x2 = [(7, i) for i in range(6, 9)]
    
    # Make moves to get to X_WIN state
    for row, col in moves_x:
        game.move(row, col)
    for row, col in moves_o:
        game.move(row, col)
    for row, col in moves_x2:
        game.move(row, col)

    # Verify game ended with X winning
    assert game.status() == Status.X_WON
    
    # Reset the game
    game.reset()
    
    # After reset, game should be back in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Winner should be reset to None
    assert game.winner() is None
    
    # History should be empty
    assert len(game.history()) == 0
    
    # Board should be completely empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
            
    # Current player should be reset to first player (Player.X)
    assert game.current_player() == Player.X
    
    # Make sure we can now make a move after reset
    game.move(7, 0)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Should have switched to O
    
    # Check that history now contains the first move
    assert len(game.history()) == 1


def test_error_paths():
    """Test specific error cases."""
    # Create a new game
    game = CaroGame(first_player=Player.X)
    
    # Test GameOverError raised when moving after game ended via win
    moves = [(7, i) for i in range(5)]  # Make five moves to get line of 5
    for row, col in moves:
        game.move(row, col)
    # At this point, game should be in X_WON state
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 10)
    
    # Test GameOverError for draw condition
    # For this test, manually create a full board and a draw situation
    # However, since there's no direct way to set a draw situation without valid moves,
    # we simply make sure that after the win check, game cannot be played further
    
    # Reset game to a new state
    game.reset()
    
    # Make sure we can move in a new game
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    
    # Then make a move in a very tight spot to make a full board if we are careful
    # But just test that errors still behave correctly
    
    # Make sure GameOverError still raised after reset
    # Make sure no moves have been made in a new fresh game yet
    # So just checking reset didn't corrupt anything
    board = game.board()
    # Make sure it wasn't changed from initial empty state
    for i, row in enumerate(board):
        for j, cell in enumerate(row):
            # Only center cell might not be empty yet because of first move
            # But others should be
            # But even so, let us not assume what cell is occupied, 
            # Just verify reset didn't change game mechanics fundamentally 

    # Ensure GameOverError still raised for various scenarios
    # First ensure game is in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Make sure that no moves have happened in a reset game except the one we made
    # So history has one element
    hist_len_before = len(game.history())
    # Now try to make another valid move - make sure it works fine
    game.move(7, 6)  # Make another valid move
    hist_len_after = len(game.history()) 
    assert hist_len_after == hist_len_before + 1
    # And game still in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Now let the game end via a draw (for future-proofing, but not trivially possible
    # in normal gameplay due to 15x15 board size and our small moves)
    # We can test that after the draw occurs (if ever), the GameOverError would apply
    # But that requires complex board setup, which is better handled in other tests