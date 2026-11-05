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
from python_snake_game.snake import Snake, Direction
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization() -> None:
    """
    Test that the Game class initializes correctly.
    """
    # Create a game instance with default parameters
    game = Game()
    
    # Verify game attributes are initialized
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert game._cell_size == 30
    assert game._game_over is False
    assert game._score == 0
    
    # Verify game objects are created
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify snake initial position
    expected_initial_body = [(10, 10), (9, 10), (8, 10)]
    assert game._snake.body == expected_initial_body


def test_snake_movement() -> None:
    """
    Test that the snake moves correctly in different directions.
    """
    # Create a snake with initial position
    initial_position = [(5, 5)]
    snake = Snake(initial_position)
    
    # Test moving right (default direction)
    snake.move()
    assert snake.head == (6, 5)
    
    # Change direction to up and move
    snake.change_direction(Direction.UP)
    snake.move()
    assert snake.head == (6, 4)
    
    # Change direction to left and move
    snake.change_direction(Direction.LEFT)
    snake.move()
    assert snake.head == (5, 4)
    
    # Change direction to down and move
    snake.change_direction(Direction.DOWN)
    snake.move()
    assert snake.head == (5, 5)


def test_food_generation() -> None:
    """
    Test that food generates at valid positions.
    """
    # Create food with a small grid
    food = Food(10, 10)
    
    # Generate new food multiple times and verify positions
    for _ in range(100):
        old_position = food.position
        food.generate_food()
        new_position = food.position
        
        # Verify new position is different from old one
        assert new_position != old_position
        
        # Verify position is within grid bounds
        assert 0 <= new_position[0] < 10
        assert 0 <= new_position[1] < 10


def test_collision_detection() -> None:
    """
    Test collision detection logic.
    """
    # Create game objects
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    
    # Create collision detector with matching grid size
    collision = Collision(10, 10)
    
    # Test food collision (should be true when snake head matches food position)
    food._position = (5, 5)  # Place food where snake is
    assert collision.check_collision(snake, food) is True
    
    # Test no food collision (should be false when snake head doesn't match food position)
    food._position = (0, 0)  # Place food elsewhere
    assert collision.check_collision(snake, food) is False
    
    # Test boundary collision (snake head outside grid)
    snake = Snake([(-1, 5)])  # Head outside left boundary
    assert collision.check_boundary_collision(snake) is True
    
    snake = Snake([(10, 5)])  # Head outside right boundary
    assert collision.check_boundary_collision(snake) is True
    
    snake = Snake([(5, -1)])  # Head outside top boundary
    assert collision.check_boundary_collision(snake) is True
    
    snake = Snake([(5, 10)])  # Head outside bottom boundary
    assert collision.check_boundary_collision(snake) is True
    
    # Test no boundary collision (snake head inside grid)
    snake = Snake([(5, 5)])  # Head inside grid
    assert collision.check_boundary_collision(snake) is False
    
    # Test self collision (snake collides with itself)
    snake = Snake([(5, 5), (4, 5), (3, 5), (5, 5)])  # Head collides with body
    assert collision.check_self_collision(snake) is True
    
    # Test no self collision (snake doesn't collide with itself)
    snake = Snake([(5, 5), (4, 5), (3, 5)])  # No self collision
    assert collision.check_self_collision(snake) is False


def test_runtime_wiring() -> None:
    """
    Test basic runtime wiring by importing and using all modules.
    """
    # Test that all modules can be imported without errors
    from python_snake_game import Game, Snake, Food, Collision
    
    # Test creating instances of all classes
    game = Game()
    snake = Snake([(0, 0)])
    food = Food(10, 10)
    collision = Collision(10, 10)
    
    # Verify all instances are created correctly
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Verify we can access the classes from the package
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')


def test_main_function_integration() -> None:
    """
    Test integration of main function with game components.
    """
    # Mock pygame to avoid actual window creation
    with patch('pygame.init') as mock_init, \
         patch('pygame.display.set_mode') as mock_set_mode, \
         patch('pygame.display.flip') as mock_flip, \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.quit') as mock_quit:
        
        # Mock the event handling to simulate a quit event
        mock_event_get.return_value = [MagicMock(type=pygame.QUIT)]
        
        # Mock pygame modules
        mock_init.return_value = None
        mock_set_mode.return_value = MagicMock()
        mock_clock.return_value = MagicMock()
        mock_flip.return_value = None
        mock_quit.return_value = None
        
        # Import main function
        from Main import main
        
        # Call main function and expect it to return None (success)
        result = main()
        
        # Since we're mocking pygame events to quit immediately,
        # the function should return None indicating success
        assert result is None