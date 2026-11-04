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


def test_runtime_wiring():
    """Test that all core modules can be imported and instantiated."""
    # Test importing and instantiating Game
    game = Game()
    assert isinstance(game, Game)
    
    # Test importing and instantiating Snake
    snake = Snake((100, 100))
    assert isinstance(snake, Snake)
    
    # Test importing and instantiating Food
    food = Food((800, 600))
    assert isinstance(food, Food)
    
    # Test importing and instantiating Collision
    collision = Collision((800, 600))
    assert isinstance(collision, Collision)


def test_core_rule():
    """Test one small core rule: snake movement and position tracking."""
    # Create a snake at position (100, 100)
    snake = Snake((100, 100))
    
    # Verify initial position
    assert snake.head == (100, 100)
    assert snake.length == 1
    
    # Move the snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # Verify new position after moving right
    assert snake.head == (120, 100)  # 20 pixels right (segment_size = 20)
    
    # Move the snake down
    snake.change_direction((0, 1))
    snake.move()
    
    # Verify new position after moving down
    assert snake.head == (120, 120)  # 20 pixels down
    
    # Grow the snake
    snake.grow()
    
    # Verify length increased
    assert snake.length == 2
    
    # Get all positions
    positions = snake.get_positions()
    assert len(positions) == 2
    assert positions[0] == (120, 120)  # Head
    assert positions[1] == (120, 100)  # Tail (same as previous head)


def test_food_generation():
    """Test food generation logic."""
    # Create food with standard grid size
    food = Food((800, 600))
    
    # Verify initial position
    assert isinstance(food.get_position(), tuple)
    assert len(food.get_position()) == 2
    
    # Create a snake to test collision avoidance
    snake = Snake((100, 100))
    
    # Generate food avoiding snake position
    food.generate_food(snake.get_positions())
    
    # Verify food position is different from snake head
    assert food.get_position() != snake.head


def test_collision_detection():
    """Test collision detection logic."""
    # Create collision handler with standard grid size
    collision = Collision((800, 600))
    
    # Test wall collision - inside boundary
    assert not collision.check_wall_collision((100, 100))
    
    # Test wall collision - outside boundary
    assert collision.check_wall_collision((-10, 100))
    assert collision.check_wall_collision((810, 100))
    assert collision.check_wall_collision((100, -10))
    assert collision.check_wall_collision((100, 610))
    
    # Test self collision
    snake_positions = [(100, 100), (80, 100), (60, 100), (100, 100)]  # Head collides with itself
    assert collision.check_self_collision(snake_positions)
    
    # Test no self collision
    snake_positions = [(100, 100), (80, 100), (60, 100)]
    assert not collision.check_self_collision(snake_positions)
    
    # Test food collision
    assert collision.check_food_collision((100, 100), (100, 100))
    assert not collision.check_food_collision((100, 100), (120, 100))


def test_game_initialization():
    """Test that game initializes correctly."""
    game = Game()
    
    # Verify game components are initialized
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify game state
    assert not game.running
    assert game.score == 0
    assert not game.game_over


def test_game_restart():
    """Test game restart functionality."""
    game = Game()
    
    # Modify game state
    game.score = 50
    game.game_over = True
    
    # Restart game
    game.restart_game()
    
    # Verify state reset
    assert game.score == 0
    assert not game.game_over
    assert game.snake.length == 1
    assert game.snake.head == (400, 300)  # Default center position