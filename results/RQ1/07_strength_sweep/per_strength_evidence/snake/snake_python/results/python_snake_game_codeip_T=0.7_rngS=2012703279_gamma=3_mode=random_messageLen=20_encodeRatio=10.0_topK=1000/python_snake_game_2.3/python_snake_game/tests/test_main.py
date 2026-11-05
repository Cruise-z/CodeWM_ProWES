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
    
    # Verify the snake moved one step to the right (default direction)
    expected_head = (6, 5)
    assert snake.head == expected_head
    
    # Move again
    snake.move()
    expected_head = (7, 5)
    assert snake.head == expected_head


def test_snake_growth() -> None:
    """
    Test that the snake grows when instructed.
    """
    # Create a snake at a known position
    snake = Snake((5, 5))
    
    # Store initial body length
    initial_length = len(snake.body)
    
    # Grow the snake
    snake.grow()
    
    # Move the snake to apply growth
    snake.move()
    
    # Verify the snake grew by one segment
    assert len(snake.body) == initial_length + 1


def test_food_generation() -> None:
    """
    Test that food can be generated at random positions.
    """
    # Create food with a specific grid size
    food = Food((10, 10))
    
    # Store initial position
    initial_position = food.position
    
    # Generate new food
    new_position = food.generate_food()
    
    # Verify that a new position was generated
    assert new_position != initial_position
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2


def test_collision_detection() -> None:
    """
    Test that collision detection works correctly.
    """
    # Create a collision checker
    collision = Collision()
    
    # Test position that should collide
    position = (5, 5)
    other_positions = [(5, 5), (6, 5)]
    
    # Verify collision detected
    assert collision.check_collision(position, other_positions) is True
    
    # Test position that should not collide
    position = (7, 7)
    other_positions = [(5, 5), (6, 5)]
    
    # Verify no collision
    assert collision.check_collision(position, other_positions) is False


def test_game_run_with_mocked_pygame() -> None:
    """
    Test that the game can run with mocked pygame to avoid display dependencies.
    """
    # Mock pygame to avoid actual display initialization
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.display.flip'), \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_event_get:
        
        # Mock the clock.tick method to prevent delays
        mock_clock_instance = MagicMock()
        mock_clock.return_value = mock_clock_instance
        
        # Mock event handling to simulate game exit
        mock_event_get.return_value = [
            MagicMock(type=pygame.QUIT)
        ]
        
        # Create a game instance
        game = Game()
        
        # Try to run the game (this should not raise exceptions)
        result = game.run_game()
        
        # Verify that the game returns successfully
        assert result == "Game completed successfully"


if __name__ == "__main__":
    # Run the tests
    test_game_initialization()
    test_snake_movement()
    test_snake_growth()
    test_food_generation()
    test_collision_detection()
    test_game_run_with_mocked_pygame()
    print("All tests passed!")