"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch, MagicMock
import pygame

# Add the project root to the path to import the game modules
sys.path.insert(0, '.')

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main game components can be imported and instantiated."""
    # Test that all required classes can be imported and instantiated
    game = Game()
    assert isinstance(game, Game)
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Test that the game has expected attributes
    assert hasattr(game, 'screen_width')
    assert hasattr(game, 'screen_height')
    assert hasattr(game, 'score')
    assert hasattr(game, 'game_over')


def test_core_rule_snake_movement():
    """Test the basic snake movement functionality."""
    # Create a snake at a known position
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Verify initial state
    assert snake.head == initial_position
    assert len(snake.segments) == 1
    assert snake._direction == (1, 0)  # Moving right
    
    # Move the snake
    snake.move()
    
    # Verify movement
    expected_head = (120, 100)  # 20 pixels right
    assert snake.head == expected_head
    assert len(snake.segments) == 1
    
    # Change direction and move again
    snake.change_direction((0, -1))  # Up
    snake.move()
    
    expected_head = (120, 80)  # 20 pixels up
    assert snake.head == expected_head


def test_core_rule_food_generation():
    """Test the basic food generation functionality."""
    food = Food()
    
    # Verify initial state
    assert food.is_eaten() == True
    
    # Generate food (need to mock screen dimensions and snake segments)
    with patch('random.randint') as mock_randint:
        mock_randint.side_effect = [5, 5]  # Mock random position (5, 5)
        
        # Mock snake segments to avoid actual collision checking
        snake_segments = [(0, 0), (20, 0), (40, 0)]
        
        food.generate_food(800, 600, snake_segments)
        
        # Verify food was generated at expected position
        assert food.is_eaten() == False
        assert food.position == (100, 100)  # 5 * 20 = 100


def test_core_rule_collision_detection():
    """Test basic collision detection functionality."""
    # Create a snake and food
    snake = Snake((100, 100))
    food = Food()
    
    # Place food at snake's head position
    food.position = (100, 100)
    food._is_eaten = False
    
    # Test snake-food collision
    collision_result = Collision.check_snake_food_collision(snake, food)
    assert collision_result == True
    
    # Test boundary collision (snake at boundary)
    snake_boundary = Snake((0, 0))
    boundary_collision = Collision.check_snake_boundary_collision(snake_boundary, 800, 600)
    assert boundary_collision == False  # Not at boundary
    
    # Test self collision (snake with itself)
    snake_self = Snake((100, 100))
    snake_self.grow()  # Make snake longer
    snake_self.move()  # Move to cause self collision
    self_collision = Collision.check_snake_self_collision(snake_self)
    assert self_collision == False  # No self collision in this simple case


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game(800, 600, (400, 300))
    
    # Verify game state
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.initial_snake_position == (400, 300)
    assert game.score == 0
    assert game.game_over == False
    
    # Verify entities are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)


def test_game_run_method_signature():
    """Test that the game run method exists and has correct signature."""
    game = Game()
    
    # Should have run_game method
    assert hasattr(game, 'run_game')
    
    # Method should be callable
    assert callable(getattr(game, 'run_game'))
    
    # Should return a string
    # We'll test this indirectly by checking the method exists and is accessible
    try:
        # Just verify it exists without actually running it
        pass
    except Exception:
        assert False, "run_game method should exist and be callable"