"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the core modules can be
imported and used correctly without external dependencies.
"""

import sys
import os

# Add the project root to the path to enable imports
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)) + "/..")

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_import():
    """Test that the Game class can be imported and instantiated."""
    game = Game()
    assert game is not None
    assert hasattr(game, 'snake')
    assert hasattr(game, 'food')
    assert hasattr(game, 'collision')
    assert hasattr(game, 'score')
    assert hasattr(game, 'game_over')


def test_snake_import():
    """Test that the Snake class can be imported and instantiated."""
    snake = Snake((100, 100))
    assert snake is not None
    assert hasattr(snake, 'head')
    assert hasattr(snake, 'length')
    assert hasattr(snake, 'direction')
    assert hasattr(snake, '_segments')


def test_food_import():
    """Test that the Food class can be imported and instantiated."""
    food = Food((800, 600))
    assert food is not None
    assert hasattr(food, 'grid_size')
    assert hasattr(food, 'segment_size')
    assert hasattr(food, 'position')


def test_collision_import():
    """Test that the Collision class can be imported and instantiated."""
    collision = Collision((800, 600))
    assert collision is not None
    assert hasattr(collision, 'grid_size')
    assert hasattr(collision, 'segment_size')


def test_basic_runtime_wiring():
    """Test basic runtime wiring between components."""
    # Create instances of all core components
    snake = Snake((400, 300))
    food = Food((800, 600))
    collision = Collision((800, 600))
    
    # Verify that the components can be created independently
    assert snake.head == (400, 300)
    assert food.get_position() is not None
    assert collision.grid_size == (800, 600)
    
    # Test that the snake can move
    original_head = snake.head
    snake.move()
    assert snake.head != original_head
    
    # Test that the snake can grow
    initial_length = snake.length
    snake.grow()
    assert snake.length == initial_length + 1
    
    # Test that food can be generated
    old_position = food.get_position()
    food.generate_food()
    assert food.get_position() != old_position


def test_core_rule_collision_detection():
    """Test one small core rule: collision detection between snake and food."""
    # Create components
    snake = Snake((200, 200))
    food = Food((800, 600))
    collision = Collision((800, 600))
    
    # Place food at the same position as snake head
    food.position = (200, 200)
    
    # Test collision detection
    result = collision.check_collision(snake, food)
    assert result is True
    
    # Move food away and test again
    food.position = (300, 300)
    result = collision.check_collision(snake, food)
    assert result is False


def test_core_rule_boundary_collision():
    """Test one small core rule: boundary collision detection."""
    # Create components
    snake = Snake((0, 0))
    collision = Collision((800, 600))
    
    # Test boundary collision when snake head is at boundary
    result = collision.check_boundary_collision(snake)
    assert result is True
    
    # Move snake inside boundary and test again
    snake.reset((100, 100))
    result = collision.check_boundary_collision(snake)
    assert result is False


def test_core_rule_self_collision():
    """Test one small core rule: self collision detection."""
    # Create a snake that will collide with itself
    snake = Snake((200, 200))
    
    # Manually create a situation where snake head collides with body
    # We'll simulate this by directly manipulating the segments
    snake._segments = [(200, 200), (180, 200), (160, 200), (200, 200)]
    
    # Create collision detector
    collision = Collision((800, 600))
    
    # Test self collision detection
    result = collision.check_self_collision(snake)
    assert result is True
    
    # Create a snake without self collision
    snake2 = Snake((200, 200))
    snake2._segments = [(200, 200), (180, 200), (160, 200)]
    
    result = collision.check_self_collision(snake2)
    assert result is False