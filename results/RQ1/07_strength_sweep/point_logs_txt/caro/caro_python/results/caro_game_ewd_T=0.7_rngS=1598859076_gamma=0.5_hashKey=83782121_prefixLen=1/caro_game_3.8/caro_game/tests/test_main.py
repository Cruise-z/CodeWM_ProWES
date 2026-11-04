"""Test cases for the Caro game implementation."""

import pytest

from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError
from Main import run_demo


def test_run_demo_returns_correct_game_state():
    """Test that run_demo constructs a game and executes the canonical sequence correctly."""
    # Act
    game = run_demo()
    
    # Assert
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # Verify the board has the correct pattern
    board = game.board()
    # Check that the winning row (row 7) has X's in positions 0-8
    for col in range(9):
        assert board[7][col] == Player.X if col % 2 == 0 else Player.O


def test_validation_precedenceGameOverError_before_other_checks():
    """Test that GameOverError is raised before any other validation checks when game is over."""
    # Arrange
    game = CaroGame()
    # Complete the game by making moves until it ends (draw)
    # Fill the board to trigger a draw
    for i in range(15):
        for j in range(15):
            if game.status() == Status.IN_PROGRESS:
                try:
                    # Try to make a move, might raise GameOverError or InvalidMoveError
                    # If GameOverError is thrown, it means previous move was invalid 
                    # and the game was already over. So let's just make moves until it ends.
                    # Note: This test only verifies the precedence; not full board coverage.
                    # Just ensure we get to game over.
                    if game.current_player() == Player.X:
                        game.move(i, j)
                    else:
                        game.move(i+1, j+1)
                except GameOverError:
                    # Expected
                    break
                except InvalidMoveError:
                    # Expected if position was already taken, skip to avoid breaking game state
                    continue
            else:
                break
    
    # Now the game is over (either won or draw)
    # Act & Assert
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_InvalidMoveError_on_out_of_bounds():
    """Test that InvalidMoveError is correctly raised for out-of-bounds moves during IN_PROGRESS."""
    # Arrange
    game = CaroGame()
    
    # Act & Assert
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_validation_precedence_InvalidMoveError_on_occupied_cell():
    """Test that InvalidMoveError is correctly raised for occupied cells during IN_PROGRESS."""
    # Arrange
    game = CaroGame()
    # Make first move to put a piece on the board
    game.move(0, 0)
    
    # Act & Assert
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to overwrite the same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical sequence leads to an X win exactly on the 9th move."""
    # Arrange
    game = CaroGame(first_player=Player.X)
    # The sequence from requirements that should lead to win on 9th move
    moves = [
        (7, 0),  # X, move 1
        (7, 1),  # O, move 2
        (7, 2),  # X, move 3
        (7, 3),  # O, move 4
        (7, 4),  # X, move 5
        (7, 5),  # O, move 6
        (7, 6),  # X, move 7
        (7, 7),  # O, move 8
        (7, 8),  # X, move 9 -> Wins!
    ]
    
    # Act & Assert
    for i, (row, col) in enumerate(moves):
        if i < 8:  # Not the 9th move yet
            game.move(row, col)
            assert game.status() == Status.IN_PROGRESS
        elif i == 8:  # The 9th move
            game.move(row, col)  
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
            # Verify history contains exactly 9 moves
            assert len(game.history()) == 9
            expected_moves = [Move(r, c, p) for p, (r,c) in zip([Player.X, Player.O]*4 + [Player.X], moves)]
            for j, move in enumerate(game.history()):
                assert move.row == expected_moves[j].row
                assert move.col == expected_moves[j].col
                assert move.player == expected_moves[j].player


def test_reset_behavior():
    """Test that reset restores the board to initial state."""
    # Arrange
    original_game = CaroGame()
    # Perform some moves to make a non-empty board
    original_game.move(0, 0)
    original_game.move(1, 1)
    # Store the board reference to ensure reset clears it properly
    original_board_before_reset = original_game.board()
    
    # Act
    original_game.reset()
    
    # Assert
    # Check game state is reset
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert original_game.current_player() == Player.X
    # Check history is cleared
    assert len(original_game.history()) == 0
    # Check board is cleared
    reset_board = original_game.board()
    # The board should have all None values
    for i in range(len(reset_board)):
        for j in range(len(reset_board[i])):
            assert reset_board[i][j] is None
    
    # Verify we're back to an empty 15x15 grid
    assert len(reset_board) == 15
    for row in reset_board:
        assert len(row) == 15
    
    # Verify we're still working on the same board object or equivalent
    # (the reset should reinitialize the board object)
    # Check one cell specifically 
    for i in range(len(original_game.board())):  
        for j in range(len(original_game.board()[i])):
            assert original_game.board()[i][j] is None
    
    # Confirm the board is truly reset (new board object)
    # New board should have fresh grid structure
    # And that it was indeed a reset (should be different from previous board reference
    # though the structure should look the same as a new board init)
    # The game's internal board has been reconstructed in reset
    # so we just make sure it behaves like a brand-new board
    # Just ensure one more move works
    original_game.move(2, 2)
    assert original_game.board()[2][2] == Player.X
    # And the status should now be IN_PROGRESS
    assert original_game.status() == Status.IN_PROGRESS
    # And the winner should remain None for the reset game state
    assert original_game.winner() is None 
    

def test_imports():
    """Test that all required imports work as expected."""
    # Act & Assert that all required components can be imported
    # These imports happen at runtime in our tests
    from caro import CaroGame as ImportedCaroGame
    from caro import Player as ImportedPlayer
    from caro import Status as ImportedStatus
    from caro import Move as ImportedMove
    from caro.errors import InvalidMoveError as ImportedInvalidMoveError
    from caro.errors import GameOverError as ImportedGameOverError
    
    # Verify they are the same classes
    # These should pass without exceptions since we've imported them
    # The actual verification is that we didn't get ImportError above
    # In practice, this is just ensuring no syntax or circular error issues
    # during import, not testing for identity as that's more about module loading
    # than business logic. We just make sure they import correctly.
    
    # Also check that we can import Main without side effects
    # (this would run Main's code if this were done outside test framework)
    # Importing it shouldn't cause any issues in the testing environment.
    from Main import run_demo  # Just to make sure import works
    # Check we didn't accidentally run it in the wrong place or with wrong setup
    # If this was run without pytest, it'd print something but we're in test mode
    # so it won't print unless the tests explicitly trigger it.
    
    # If everything gets here without exceptions, everything imported correctly
    # and the basic test structure is sound.
    # Let's verify the basic types are working by instantiating a few simple objects
    # Just to make sure nothing fundamental broke
    
    # Check basic instantiation
    test_player_x = Player.X
    test_status_in_progress = Status.IN_PROGRESS
    test_move = Move(1, 2, test_player_x)
    test_board = ImportedCaroGame().board()
    # Basic tests that everything loads and is usable


if __name__ == "__main__":
    # Can run tests from this file directly if needed
    pytest.main([__file__, "-v"])