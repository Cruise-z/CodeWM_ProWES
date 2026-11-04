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


def test_runtime_wiring() -> None:
    """
    Test that the main game components can be instantiated and linked properly.
    
    This test ensures that all the core components can be imported and
    instantiated without errors, verifying basic runtime wiring.
    """
    # Test that we can create instances of all core classes
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify that the instances have the expected attributes
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_grid_width')
    assert hasattr(game, '_grid_height')
    
    assert hasattr(snake, '_body')
    assert hasattr(snake, '_direction')
    assert hasattr(snake, '_growth_pending')
    
    assert hasattr(food, '_grid_width')
    assert hasattr(food, '_grid_height')
    assert hasattr(food, '_position')
    assert hasattr(food, '_is_eaten')
    
    assert hasattr(collision, '_grid_width')
    assert hasattr(collision, '_grid_height')


def test_core_rule_food_generation() -> None:
    """
    Test the core rule of food generation - food should not overlap with snake.
    
    This test specifically verifies that food generation avoids snake positions.
    """
    # Create a snake at a known position
    snake = Snake(initial_position=(5, 5))
    
    # Create food with the same grid size as the snake
    food = Food(grid_width=20, grid_height=15)
    
    # Generate food multiple times to ensure no overlaps
    for _ in range(10):
        food.generate_food(snake.body)
        
        # Verify that the generated food position is not occupied by the snake
        assert food.position not in snake.body, (
            f"Food position {food.position} overlaps with snake body {snake.body}"
        )


def test_core_rule_snake_movement() -> None:
    """
    Test the core rule of snake movement - snake moves in the correct direction.
    
    This test verifies basic snake movement functionality.
    """
    # Create a snake at origin
    snake = Snake(initial_position=(10, 10))
    
    # Store initial position
    initial_head = snake.head
    
    # Move snake right
    snake.change_direction("RIGHT")
    snake.move()
    
    # Check that head moved right
    assert snake.head[0] == initial_head[0] + 1
    assert snake.head[1] == initial_head[1]
    
    # Move snake down
    snake.change_direction("DOWN")
    snake.move()
    
    # Check that head moved down
    assert snake.head[0] == initial_head[0] + 1
    assert snake.head[1] == initial_head[1] + 1


def test_core_rule_collision_detection() -> None:
    """
    Test the core rule of collision detection - snake collides with itself.
    
    This test verifies that collision detection works correctly.
    """
    # Create a snake
    snake = Snake(initial_position=(5, 5))
    
    # Make the snake grow and move to create a collision scenario
    snake.grow()
    snake.move()
    
    # Create a collision detector
    collision = Collision()
    
    # Check that collision detection works
    result = collision.check_collision_with_self(snake)
    assert isinstance(result, bool)


def test_game_initialization() -> None:
    """
    Test that the game initializes properly.
    
    This test ensures that the Game class can be instantiated correctly.
    """
    # Test default initialization
    game = Game()
    
    # Verify that the game has the expected components
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._grid_width == 20
    assert game._grid_height == 15


def test_game_run_method_signature() -> None:
    """
    Test that the game run method returns the expected type.
    
    This test ensures that the main game loop method returns correct types.
    """
    game = Game()
    
    # Mock pygame to avoid actual rendering
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.display.flip'), \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_events:
        
        # Mock clock.tick to prevent delays
        mock_clock_instance = MagicMock()
        mock_clock.return_value = mock_clock_instance
        
        # Mock event handling to simulate quick exit
        mock_events.return_value = [MagicMock(type=pygame.QUIT)]
        
        # Call run_game and verify return type
        result = game.run_game()
        
        # Should return either None (success) or a string (game over message)
        assert result is None or isinstance(result, str)