"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, following the protocol requirements.
"""

import sys
from unittest.mock import patch, MagicMock
import pytest

# Import the modules that should be tested
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Verify game attributes are set correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_width == 20
    assert game.grid_height == 20
    assert game.segment_size == 20
    
    # Verify game objects are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert game.score == 0
    assert game.game_over is False


def test_snake_initialization():
    """Test that the Snake class can be initialized properly."""
    snake = Snake()
    
    # Verify snake attributes
    assert snake.segment_size == 20
    assert snake.segments == [(100, 100)]
    assert snake.direction == (1, 0)


def test_food_initialization():
    """Test that the Food class can be initialized properly."""
    food = Food()
    
    # Verify food attributes
    assert food.grid_width == 20
    assert food.grid_height == 20
    assert food.segment_size == 20
    assert food.screen_width == 800
    assert food.screen_height == 600
    assert food.max_x == 780  # 800 - 20
    assert food.max_y == 580  # 600 - 20


def test_collision_food_detection():
    """Test the food collision detection logic."""
    # Test when snake head is at the same position as food
    snake_head = (100, 100)
    food_position = (100, 100)
    
    result = Collision.check_food_collision(snake_head, food_position)
    assert result is True
    
    # Test when snake head is not at the same position as food
    snake_head = (100, 100)
    food_position = (150, 150)
    
    result = Collision.check_food_collision(snake_head, food_position)
    assert result is False


def test_collision_boundary_detection():
    """Test the boundary collision detection logic."""
    # Test when snake head is within boundaries
    snake_head = (100, 100)
    
    result = Collision.check_boundary_collision(snake_head)
    assert result is False
    
    # Test when snake head is outside left boundary
    snake_head = (-10, 100)
    
    result = Collision.check_boundary_collision(snake_head)
    assert result is True
    
    # Test when snake head is outside right boundary
    snake_head = (810, 100)
    
    result = Collision.check_boundary_collision(snake_head)
    assert result is True
    
    # Test when snake head is outside top boundary
    snake_head = (100, -10)
    
    result = Collision.check_boundary_collision(snake_head)
    assert result is True
    
    # Test when snake head is outside bottom boundary
    snake_head = (100, 610)
    
    result = Collision.check_boundary_collision(snake_head)
    assert result is True


def test_collision_self_detection():
    """Test the self collision detection logic."""
    # Test when snake has no self-collision
    segments = [(100, 100), (80, 100), (60, 100)]
    
    result = Collision.check_self_collision(segments)
    assert result is False
    
    # Test when snake has self-collision
    segments = [(100, 100), (80, 100), (100, 100)]  # Head collides with segment
    
    result = Collision.check_self_collision(segments)
    assert result is True


def test_game_run_method():
    """Test that the game can run without errors."""
    # Mock pygame to avoid actual display initialization
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.quit'):
        
        # Setup mocks for the event handling
        mock_event_get.return_value = [
            MagicMock(type=pygame.QUIT)
        ]
        
        # Setup mocks for clock
        mock_clock_instance = MagicMock()
        mock_clock.return_value = mock_clock_instance
        
        # Create a game instance
        game = Game()
        
        # Call run_game and verify it doesn't raise exceptions
        try:
            status = game.run_game()
            assert status in ["success", "game_over"]
        except Exception as e:
            pytest.fail(f"Game.run_game() raised an exception: {e}")


def test_snake_movement():
    """Test snake movement logic."""
    snake = Snake(initial_position=(100, 100))
    
    # Move snake right initially
    snake.move()
    expected_position = (120, 100)  # 100 + 1*20
    assert snake.get_head_position() == expected_position
    
    # Change direction to down and move
    snake.change_direction((0, 1))
    snake.move()
    expected_position = (120, 120)  # 100 + 1*20
    assert snake.get_head_position() == expected_position


def test_snake_growth():
    """Test snake growth logic."""
    snake = Snake(initial_position=(100, 100))
    
    # Record initial segments
    initial_segments = snake.get_segments()
    initial_length = len(initial_segments)
    
    # Grow the snake
    snake.grow()
    
    # Check that length increased by 1
    new_segments = snake.get_segments()
    assert len(new_segments) == initial_length + 1
    
    # Check that the new segment was added at the tail
    tail_position = initial_segments[-1]
    assert new_segments[-1] == tail_position


def test_food_generation():
    """Test food generation logic."""
    food = Food()
    
    # Record initial position
    initial_position = food.get_position()
    
    # Generate new food
    food.generate_food()
    
    # Position should have changed
    new_position = food.get_position()
    assert new_position != initial_position
    
    # Position should be within valid range
    assert 0 <= new_position[0] <= 780  # max_x = 800 - 20
    assert 0 <= new_position[1] <= 580  # max_y = 600 - 20


def test_main_function():
    """Test the main function from Main.py."""
    # We don't actually test the full main function since it would require
    # pygame initialization, but we verify it imports and runs without errors
    try:
        from Main import main
        # Just verify that main function exists and can be called
        # without importing the whole module to avoid side effects
        assert callable(main)
    except ImportError:
        pytest.fail("Could not import main function from Main")


if __name__ == "__main__":
    # Run the tests directly if this file is executed
    pytest.main([__file__, "-v"])