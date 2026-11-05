"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch, MagicMock
from typing import Any, Optional

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake, Position
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization() -> None:
    """
    Test that the Game class initializes correctly.
    """
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that the game has the expected components
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._running is False
    assert game._score == 0


def test_snake_movement() -> None:
    """
    Test that the snake moves correctly.
    """
    # Create a snake at a known position
    initial_position = Position(10, 10)
    snake = Snake(initial_position)
    
    # Store the initial head position
    original_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Verify the snake moved one step to the right (default direction)
    expected_new_head = Position(original_head.x + 1, original_head.y)
    assert snake.head == expected_new_head


def test_food_generation() -> None:
    """
    Test that food is generated at a random position.
    """
    # Create food with a small grid for easier testing
    food = Food(grid_width=5, grid_height=5)
    
    # Generate new food
    new_position = food.generate_food()
    
    # Verify the new position is within bounds
    assert 0 <= new_position.x < 5
    assert 0 <= new_position.y < 5


def test_collision_detection() -> None:
    """
    Test collision detection logic.
    """
    # Create game components
    snake = Snake(Position(5, 5))
    food = Food(grid_width=10, grid_height=10)
    collision = Collision(grid_width=10, grid_height=10)
    
    # Test collision with food (should be True)
    snake._body = [Position(5, 5)]  # Snake head at food position
    self_collision, boundary_collision = collision.check_collision(snake, food)
    
    assert self_collision is False  # Not colliding with self yet
    assert boundary_collision is False  # Not colliding with boundary


def test_game_reset() -> None:
    """
    Test that the game can be reset properly.
    """
    # Create a game instance
    game = Game()
    
    # Modify some game state
    game._score = 10
    game._snake.grow()
    
    # Reset the game
    game.reset()
    
    # Verify the game state is reset
    assert game.score == 0
    assert len(game._snake.body) == 1  # Should only have head
    assert game._running is False


def test_main_function_runtime_wiring() -> None:
    """
    Test the main function's runtime wiring.
    """
    # Mock pygame to avoid actual initialization
    with patch('pygame.init') as mock_init, \
         patch('pygame.display.set_mode') as mock_display, \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.quit') as mock_quit:
        
        # Set up mocks
        mock_display.return_value = MagicMock()
        mock_clock.return_value = MagicMock()
        
        # Create a game instance and mock its run_game method
        game = Game()
        game.run_game = MagicMock(return_value="Game completed")
        
        # Import main function
        from Main import main
        
        # Call main function
        result = main()
        
        # Verify the result
        assert result == "Game completed"