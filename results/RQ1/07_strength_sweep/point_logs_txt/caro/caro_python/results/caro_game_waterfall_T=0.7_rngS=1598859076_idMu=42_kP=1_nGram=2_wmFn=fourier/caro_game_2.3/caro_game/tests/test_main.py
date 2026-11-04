"""Automated tests for the Caro game implementation focusing on runtime wiring and core behaviors."""

import pytest
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring_and_canonical_win():
    """Test that Main.run_demo() returns a terminal game with X win after nine moves."""
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    
    # Verify moves are correct (X starts, alternating)
    expected_moves = [
        Move(7, 5, Player.X),
        Move(7, 6, Player.O),
        Move(7, 7, Player.X),
        Move(7, 8, Player.O),
        Move(7, 9, Player.X),
        Move(7, 10, Player.O),
        Move(7, 11, Player.X),
        Move(7, 12, Player.O),
        Move(7, 13, Player.X),
    ]
    assert history == expected_moves
    
    # Verify winner is X
    assert final_game.winner() == Player.X
    
    # Verify board reflects the final state
    board = final_game.board()
    assert board[7][5] == Player.X
    assert board[7][6] == Player.O
    assert board[7][7] == Player.X
    assert board[7][8] == Player.O
    assert board[7][9] == Player.X
    assert board[7][10] == Player.O
    assert board[7][11] == Player.X
    assert board[7][12] == Player.O
    assert board[7][13] == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win state
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 7)  # X
    game.move(7, 8)  # O
    game.move(7, 9)  # X
    game.move(7, 10)  # O
    game.move(7, 11)  # X
    game.move(7, 12)  # O
    game.move(7, 13)  # X - This should cause X to win
    
    # Game should now be in X_WON state
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 14)
    
    # Even if the move is in bounds and empty, GameOverError should take precedence
    # But we can't easily create such a scenario since all cells are filled in our win case
    # So just test that we can't move after game over


def test_invalid_move_errors():
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied positions."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond 15x15 board
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond 15x15 board
    
    # Test occupied cell
    game.move(7, 7)  # X places at (7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to place O at same position
    
    # Verify game state unchanged after invalid move attempts
    assert game.current_player() == Player.O  # Should still be O's turn
    assert game.status() == Status.IN_PROGRESS  # Game should still be in progress
    board = game.board()
    assert board[7][7] == Player.X  # Cell should still have X


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence results in a horizontal win on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Make first eight moves
    moves = [(7, 5), (7, 6), (7, 7), (7, 8), (7, 9), (7, 10), (7, 11), (7, 12)]
    for i, (r, c) in enumerate(moves):
        if i % 2 == 0:
            game.move(r, c)  # X's turn
            assert game.status() == Status.IN_PROGRESS
        else:
            game.move(r, c)  # O's turn
            assert game.status() == Status.IN_PROGRESS
            
    # Now make the ninth move that should cause X to win
    game.move(7, 13)  # X's turn
    
    # Check that game is won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Check the history has 9 moves
    hist = game.history()
    assert len(hist) == 9
    
    # Check the last move was X at (7, 13)
    assert hist[-1] == Move(7, 13, Player.X)


def test_reset_behavior():
    """Test that reset restores the game to initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Perform some moves to establish a non-initial state
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    
    # Verify game is in progress
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify state is back to initial conditions
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board = game.board()
    for i in range(len(board)):
        for j in range(len(board[i])):
            assert board[i][j] is None