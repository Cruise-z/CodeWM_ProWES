"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation.
"""

import sys
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert game.grid_width == 20
    assert game.grid_height == 15
    assert game.cell_size == 30
    assert game.score == 0
    assert game.game_over is False


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    snake = Snake()
    
    assert snake.head == (10, 10)
    assert snake.segments == [(10, 10)]


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(20, 15)
    
    assert food.position[0] >= 0
    assert food.position[0] < 20
    assert food.position[1] >= 0
    assert food.position[1] < 15


def test_collision_initialization():
    """Test that the Collision class initializes correctly."""
    collision = Collision()
    
    # Collision class is static, so nothing to test here except existence
    assert collision is not None


def test_game_run_method_returns_string():
    """Test that the game run method returns a string."""
    # Mock pygame to avoid actual initialization
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'), \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.quit'):
        
        # Setup mock events to immediately exit the game loop
        mock_event_get.return_value = [
            MagicMock(type=pygame.QUIT)
        ]
        
        # Create a game instance and run it
        game = Game()
        result = game.run_game()
        
        # Verify that the result is a string
        assert isinstance(result, str)


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create a simple snake and food
    snake = Snake((5, 5))
    food = Food(10, 10)
    food._position = (5, 5)  # Place food at snake head
    
    # Create collision detector
    collision = Collision()
    
    # Check collision when snake eats food
    snake_collided, food_eaten = collision.check_collision(
        snake, food, 10, 10
    )
    
    # Should detect that food was eaten
    assert food_eaten is True
    assert snake_collided is False


def test_snake_movement():
    """Test that snake movement works correctly."""
    snake = Snake((5, 5))
    
    # Store initial position
    initial_head = snake.head
    
    # Move snake
    snake.move()
    
    # Head should have moved
    assert snake.head != initial_head
    
    # Check that segments list has correct structure
    assert len(snake.segments) == 1
    assert snake.segments[0] == snake.head


def test_snake_growth():
    """Test that snake growth works correctly."""
    snake = Snake((5, 5))
    
    # Store initial length
    initial_length = len(snake.segments)
    
    # Grow snake
    snake.grow()
    
    # Length should increase
    assert len(snake.segments) == initial_length + 1


def test_snake_direction_change():
    """Test that snake direction change works correctly."""
    snake = Snake((5, 5))
    
    # Store initial direction
    initial_direction = snake._direction
    
    # Change direction
    snake.change_direction((0, -1))  # Up
    
    # Direction should have changed
    assert snake._direction != initial_direction
    assert snake._direction == (0, -1)


def test_snake_self_collision():
    """Test that snake self collision detection works."""
    # Create a snake that will collide with itself
    snake = Snake((5, 5))
    snake._segments = [(5, 5), (5, 6), (5, 5)]  # Create a self-collision
    
    # Check for self collision
    collision_detected = snake.check_self_collision()
    
    # Should detect collision
    assert collision_detected is True


def test_food_generation():
    """Test that food generation produces valid positions."""
    food = Food(10, 10)
    
    # Generate new food
    food.generate_food()
    
    # Check that food position is within bounds
    assert 0 <= food.position[0] < 10
    assert 0 <= food.position[1] < 10