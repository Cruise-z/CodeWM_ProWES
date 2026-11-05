"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch, MagicMock
from typing import Any

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game(width=10, height=10, cell_size=20)
    
    # Verify game attributes are set correctly
    assert game._width == 10
    assert game._height == 10
    assert game._cell_size == 20
    assert game._score == 0
    assert game._game_over is False
    
    # Verify game objects are created
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake(initial_position=(5, 5))
    
    # Test initial state
    assert snake.head == (5, 5)
    assert len(snake.body) == 1
    
    # Move the snake
    snake.move()
    assert snake.head == (6, 5)  # Moving right by default
    
    # Change direction and move again
    snake.change_direction((0, -1))  # Up
    snake.move()
    assert snake.head == (6, 4)


def test_food_generation():
    """Test food position generation."""
    food = Food(width=10, height=10)
    
    # Verify initial position is within bounds
    pos = food.position
    assert 0 <= pos[0] < 10
    assert 0 <= pos[1] < 10
    
    # Generate new food and verify it's different
    old_pos = food.position
    food.generate_food()
    new_pos = food.position
    
    # They might be the same, but they should both be valid
    assert 0 <= new_pos[0] < 10
    assert 0 <= new_pos[1] < 10


def test_collision_detection():
    """Test collision detection between snake and food."""
    snake = Snake(initial_position=(5, 5))
    food = Food(width=10, height=10)
    
    # Set food to same position as snake head
    food._position = (5, 5)
    
    # Check collision
    collision = Collision()
    assert collision.check_snake_food_collision(snake, food) is True
    
    # Move food away and check again
    food._position = (0, 0)
    assert collision.check_snake_food_collision(snake, food) is False


def test_game_over_conditions():
    """Test game over conditions."""
    snake = Snake(initial_position=(0, 0))
    collision = Collision()
    
    # Test boundary collision
    assert collision.check_snake_boundary_collision(snake, 10, 10) is False
    
    # Move snake outside boundary
    snake._body = [(10, 0)]  # Right boundary
    assert collision.check_snake_boundary_collision(snake, 10, 10) is True
    
    # Reset snake
    snake.reset()
    snake._body = [(0, 0)]  # Left boundary
    assert collision.check_snake_boundary_collision(snake, 10, 10) is True
    
    # Test self collision
    snake.reset()
    snake._body = [(5, 5), (6, 5), (7, 5), (5, 5)]  # Head collides with body
    assert collision.check_snake_self_collision(snake) is True


def test_runtime_wiring():
    """Test that the runtime entry point works correctly."""
    # Mock pygame to avoid actual window creation
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.display.flip'), \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_event_get:
        
        # Mock clock.tick to avoid delays
        mock_clock_instance = MagicMock()
        mock_clock.return_value = mock_clock_instance
        
        # Mock event handling to simulate normal operation
        mock_event_get.return_value = [
            MagicMock(type=pygame.QUIT)
        ]
        
        # Create game and run it
        game = Game(width=5, height=5, cell_size=10)
        
        # This should not raise any exceptions
        result = game.run_game()
        
        # Verify the result is a string
        assert isinstance(result, str)
        
        # Verify game over was set
        assert game._game_over is True


def test_headless_functionality():
    """Test core game logic without UI dependencies."""
    # Test snake growth
    snake = Snake(initial_position=(5, 5))
    initial_length = len(snake.body)
    
    snake.grow()
    snake.move()
    
    # Should have grown by 1 segment
    assert len(snake.body) == initial_length + 1
    
    # Test food consumption
    food = Food(width=10, height=10)
    snake._body = [(5, 5)]
    food._position = (5, 5)
    
    collision = Collision()
    assert collision.check_snake_food_collision(snake, food) is True
    
    # Test score increment
    game = Game(width=10, height=10)
    original_score = game._score
    game._snake._body = [(5, 5)]
    game._food._position = (5, 5)
    game._update()
    
    assert game._score == original_score + 1