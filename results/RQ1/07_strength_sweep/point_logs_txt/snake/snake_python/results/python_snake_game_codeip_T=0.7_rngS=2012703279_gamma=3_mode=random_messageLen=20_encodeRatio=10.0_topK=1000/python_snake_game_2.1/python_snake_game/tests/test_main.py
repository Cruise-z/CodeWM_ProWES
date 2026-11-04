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
    
    # Verify that the game components are properly initialized
    assert game is not None
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._score == 0
    assert game._game_over is False


def test_snake_movement() -> None:
    """
    Test that the snake can move correctly.
    """
    # Create a snake at a known position
    snake = Snake((5, 5))
    
    # Store initial position
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Verify that the snake moved one step to the right (default direction)
    expected_head = (6, 5)
    assert snake.head == expected_head


def test_food_generation() -> None:
    """
    Test that food can be generated at random positions.
    """
    # Create food with a small grid for easier testing
    food = Food((10, 10))
    
    # Store initial position
    initial_position = food.position
    
    # Generate new food
    food.generate_food()
    
    # Verify that the position changed
    assert food.position != initial_position


def test_collision_detection() -> None:
    """
    Test that collision detection works correctly.
    """
    # Create a collision checker
    collision = Collision()
    
    # Test collision with empty list
    assert collision.check_collision((0, 0), []) is False
    
    # Test collision with matching position
    assert collision.check_collision((1, 1), [(0, 0), (1, 1), (2, 2)]) is True
    
    # Test non-collision
    assert collision.check_collision((3, 3), [(0, 0), (1, 1), (2, 2)]) is False


def test_snake_growth() -> None:
    """
    Test that the snake can grow correctly.
    """
    # Create a snake at a known position
    snake = Snake((5, 5))
    
    # Store initial body length
    initial_length = len(snake.body)
    
    # Grow the snake
    snake.grow()
    
    # Move the snake to apply growth
    snake.move()
    
    # Verify that the snake grew by one segment
    assert len(snake.body) == initial_length + 1


def test_runtime_wiring() -> None:
    """
    Test basic runtime wiring by creating and running a minimal game instance.
    """
    # Mock pygame to avoid actual initialization
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.display.flip'), \
         patch('pygame.time.Clock'), \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.quit'):
        
        # Mock events to simulate game exit
        mock_event_get.return_value = [
            MagicMock(type=pygame.QUIT)
        ]
        
        # Create and run a minimal game
        game = Game()
        result = game.run_game()
        
        # Verify that the game ran without error
        assert result is not None
        assert "Game completed successfully" in result


if __name__ == "__main__":
    # Run all tests if this file is executed directly
    test_game_initialization()
    test_snake_movement()
    test_food_generation()
    test_collision_detection()
    test_snake_growth()
    test_runtime_wiring()
    print("All tests passed!")