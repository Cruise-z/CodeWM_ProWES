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
        
        # Setup mocks for the clock
        mock_clock_instance = MagicMock()
        mock_clock.return_value = mock_clock_instance
        
        # Create game instance
        game = Game()
        
        # Call run_game and verify it doesn't raise exceptions
        try:
            status = game.run_game()
            assert status in ["success", "game_over"]
        except Exception as e:
            pytest.fail(f"run_game raised an exception: {e}")


def test_snake_movement():
    """Test that snake movement works correctly."""
    snake = Snake(initial_position=(100, 100))
    
    # Store initial state
    initial_segments = snake.get_segments()
    
    # Move snake
    snake.move()
    
    # Check that snake moved
    new_segments = snake.get_segments()
    assert len(new_segments) == len(initial_segments)
    
    # Check that head moved in correct direction
    head_x, head_y = new_segments[0]
    assert head_x == 120  # 100 + 1 * 20
    assert head_y == 100


def test_snake_growth():
    """Test that snake growth works correctly."""
    snake = Snake(initial_position=(100, 100))
    
    # Store initial state
    initial_length = len(snake.get_segments())
    
    # Grow snake
    snake.grow()
    
    # Check that snake grew
    new_length = len(snake.get_segments())
    assert new_length == initial_length + 1


def test_snake_direction_change():
    """Test that snake direction changes work correctly."""
    snake = Snake(initial_position=(100, 100))
    
    # Store initial direction
    initial_direction = snake.direction
    
    # Change direction
    snake.change_direction((0, -1))  # Up
    
    # Check that direction changed
    assert snake.direction == (0, -1)
    
    # Try to reverse direction (should not change)
    snake.change_direction((0, 1))  # Down
    
    # Direction should remain unchanged
    assert snake.direction == (0, -1)


def test_food_generation():
    """Test that food generation works correctly."""
    food = Food()
    
    # Store initial position
    initial_position = food.get_position()
    
    # Generate new food
    food.generate_food()
    
    # Position should have changed
    new_position = food.get_position()
    assert new_position != initial_position


def test_game_state_updates():
    """Test that game state updates work correctly."""
    game = Game()
    
    # Store initial state
    initial_score = game.score
    initial_game_over = game.game_over
    
    # Simulate a food collision scenario
    # We'll directly modify snake and food to trigger a collision
    game.snake = Snake(initial_position=(0, 0))
    game.food = Food()
    game.food.set_position((0, 0))  # Place food where snake head is
    
    # Manually update game state
    game.update_game_state()
    
    # Check that score increased
    assert game.score == initial_score + 10
    
    # Check that snake grew
    assert len(game.snake.get_segments()) == 2  # Original + 1 growth
    
    # Check that food was regenerated (different position)
    assert game.food.get_position() != (0, 0)