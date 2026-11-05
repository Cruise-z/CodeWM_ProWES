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
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization() -> None:
    """
    Test that the Game class can be initialized correctly.
    """
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that the game components were created
    assert game is not None
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._game_over is False


def test_snake_movement() -> None:
    """
    Test that the Snake class can move correctly.
    """
    # Create a snake at initial position (10, 10)
    snake = Snake((10, 10))
    
    # Get initial position
    initial_body = snake.get_body()
    assert initial_body == [(10, 10)]
    
    # Move the snake
    snake.move()
    
    # Check that the snake moved right (default direction)
    body_after_move = snake.get_body()
    assert body_after_move == [(11, 10), (10, 10)]


def test_food_generation() -> None:
    """
    Test that the Food class can generate food at random positions.
    """
    # Create food with a fixed grid size for predictable testing
    food = Food((20, 20))
    
    # Get initial food position
    initial_position = food.get_position()
    assert isinstance(initial_position, tuple)
    assert len(initial_position) == 2
    assert 0 <= initial_position[0] < 20
    assert 0 <= initial_position[1] < 20
    
    # Generate new food
    food.generate_food()
    new_position = food.get_position()
    
    # Should have a new position (may be the same due to randomness, but valid)
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2
    assert 0 <= new_position[0] < 20
    assert 0 <= new_position[1] < 20


def test_collision_detection() -> None:
    """
    Test that the Collision class can detect different types of collisions.
    """
    # Create game components
    grid_size = (20, 20)
    collision_detector = Collision(grid_size)
    
    # Test no collision case
    snake = Snake((5, 5))
    food = Food(grid_size)
    
    # Move snake away from food to avoid food collision
    snake.move()
    collision_result = collision_detector.check_collision(snake, food)
    assert collision_result == "none"
    
    # Test boundary collision
    boundary_snake = Snake((0, 0))
    # Move left to hit boundary
    boundary_snake.change_direction((-1, 0))
    boundary_snake.move()
    collision_result = collision_detector.check_collision(boundary_snake, food)
    assert collision_result == "boundary"
    
    # Test self collision
    self_collision_snake = Snake((5, 5))
    # Make snake grow and then move to collide with itself
    self_collision_snake.grow()
    self_collision_snake.change_direction((1, 0))
    self_collision_snake.move()
    collision_result = collision_detector.check_collision(self_collision_snake, food)
    assert collision_result == "self"


def test_runtime_wiring() -> None:
    """
    Test basic runtime wiring by ensuring all modules can be imported
    and used together without errors.
    """
    # This test ensures that the imports work and basic functionality exists
    try:
        # These imports should work without error
        from python_snake_game import Game, Snake, Food, Collision
        
        # Create instances of each class
        game = Game()
        snake = Snake()
        food = Food()
        collision = Collision()
        
        # Verify they are all instantiated correctly
        assert isinstance(game, Game)
        assert isinstance(snake, Snake)
        assert isinstance(food, Food)
        assert isinstance(collision, Collision)
        
    except ImportError as e:
        raise AssertionError(f"Failed to import required modules: {e}")
    except Exception as e:
        raise AssertionError(f"Unexpected error during runtime wiring test: {e}")


def test_main_function_exists() -> None:
    """
    Test that the main function exists and can be called.
    """
    # Import the main function
    from Main import main
    
    # Mock pygame to prevent actual window creation
    with patch('pygame.init') as mock_init, \
         patch('pygame.display.set_mode') as mock_display, \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.quit') as mock_quit:
        
        # Set up mocks
        mock_display.return_value = MagicMock()
        mock_clock.return_value = MagicMock()
        
        # Call main function
        result = main()
        
        # Verify that pygame functions were called
        mock_init.assert_called_once()
        mock_display.assert_called_once()
        mock_clock.assert_called_once()
        mock_quit.assert_called_once()
        
        # Result should be a string indicating completion
        assert result == "Game completed"