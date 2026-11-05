"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the core modules
can be imported and work together as expected.
"""

import sys
from unittest.mock import patch

# Test imports - these should be able to import successfully
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_imports():
    """Test that all required modules can be imported successfully."""
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None


def test_game_initialization():
    """Test that the Game class can be initialized with default parameters."""
    game = Game()
    assert game is not None
    assert hasattr(game, 'score')
    assert game.score == 0
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')


def test_snake_initialization():
    """Test that the Snake class can be initialized with default parameters."""
    snake = Snake()
    assert snake is not None
    assert hasattr(snake, '_body')
    assert hasattr(snake, '_direction')
    assert hasattr(snake, '_growth_pending')
    assert len(snake.body) == 1
    assert snake.head == (10, 10)
    assert snake.direction == "RIGHT"


def test_food_initialization():
    """Test that the Food class can be initialized with default parameters."""
    food = Food()
    assert food is not None
    assert hasattr(food, '_grid_size')
    assert hasattr(food, '_position')
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_class_exists():
    """Test that the Collision class exists and has expected methods."""
    assert Collision is not None
    assert hasattr(Collision, 'check_snake_food_collision')
    assert hasattr(Collision, 'check_snake_boundary_collision')
    assert hasattr(Collision, 'check_snake_self_collision')
    assert hasattr(Collision, 'check_collision')


def test_basic_runtime_wiring():
    """Test basic runtime wiring by creating instances and calling simple methods."""
    # Create game instance
    game = Game()
    
    # Verify basic properties
    assert game.score == 0
    assert not game.is_game_over()
    
    # Test snake movement (should not crash)
    game.change_snake_direction("UP")
    assert game._snake.direction == "UP"
    
    # Test game update (should not crash)
    game.update()
    assert not game.is_game_over()
    
    # Test reset functionality
    game.reset_game()
    assert game.score == 0
    assert not game.is_game_over()


def test_collision_detection():
    """Test core collision detection logic with simple scenarios."""
    # Create a simple snake at origin
    snake = Snake((0, 0))
    
    # Create food at different position
    food = Food((20, 20))
    food._position = (1, 1)  # Place food away from snake
    
    # Test food collision (should be false initially)
    assert not Collision.check_snake_food_collision(snake, food)
    
    # Move snake to food position
    snake._body = [(1, 1)]
    assert Collision.check_snake_food_collision(snake, food)
    
    # Test boundary collision (snake head at boundary)
    snake_boundary = Snake((0, 0))
    snake_boundary._direction = "LEFT"  # Move left to hit boundary
    snake_boundary.move()
    assert Collision.check_snake_boundary_collision(snake_boundary, (10, 10))
    
    # Test self collision (snake with self-intersection)
    snake_self = Snake((5, 5))
    snake_self._body = [(5, 5), (6, 5), (5, 5)]  # Self-intersecting
    assert Collision.check_snake_self_collision(snake_self)
    
    # Test collision detection (combined)
    assert Collision.check_collision(snake_boundary, food, (10, 10))
    assert Collision.check_collision(snake_self, food, (10, 10))


def test_headless_functionality():
    """Test that core functionality works without GUI dependencies."""
    # Test that we can create and manipulate objects without pygame
    snake = Snake()
    food = Food()
    
    # Test movement without rendering
    initial_head = snake.head
    snake.move()
    assert snake.head != initial_head
    
    # Test growth
    initial_length = len(snake.body)
    snake.grow()
    snake.move()
    assert len(snake.body) == initial_length + 1
    
    # Test direction changes
    original_direction = snake.direction
    snake.change_direction("UP")
    assert snake.direction != original_direction
    assert snake.direction == "UP"
    
    # Test food generation
    original_position = food.position
    food.generate_food()
    assert food.position != original_position
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2