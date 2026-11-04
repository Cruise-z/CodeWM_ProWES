"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
import pygame
from unittest.mock import patch

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that all components are properly initialized
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.running is False
    assert game.score == 0
    assert game.game_over is False


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position, 20)
    
    # Verify initial state
    assert snake.head == initial_position
    assert snake.direction == (1, 0)  # Should start moving right
    assert len(snake.segments) == 1
    assert snake.segments[0] == initial_position


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    food = Food(20, 800, 600)
    
    # Verify initial state
    assert food.segment_size == 20
    assert food.screen_width == 800
    assert food.screen_height == 600
    # Position should be set but we don't check exact values since they're random


def test_collision_initialization():
    """Test that the Collision class can be initialized correctly."""
    collision = Collision(800, 600, 20)
    
    # Verify initial state
    assert collision.screen_width == 800
    assert collision.screen_height == 600
    assert collision.segment_size == 20


def test_snake_movement():
    """Test that the snake can move correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position, 20)
    
    # Store original head position
    original_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Head should have moved one segment in the current direction (right)
    expected_head = (original_head[0] + 20, original_head[1])
    assert snake.head == expected_head


def test_snake_growth():
    """Test that the snake can grow correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position, 20)
    
    # Store original number of segments
    original_length = len(snake.segments)
    
    # Grow the snake
    snake.grow()
    
    # Length should have increased by 1
    assert len(snake.segments) == original_length + 1


def test_snake_direction_change():
    """Test that the snake can change direction correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position, 20)
    
    # Store original direction
    original_direction = snake.direction
    
    # Change direction to up
    snake.change_direction((0, -1))
    
    # Direction should have changed
    assert snake.direction != original_direction
    assert snake.direction == (0, -1)


def test_food_generation():
    """Test that food can generate a new position."""
    food = Food(20, 800, 600)
    
    # Store original position
    original_position = food.get_position()
    
    # Generate new food position
    new_position = food.generate_food([])
    
    # New position should be different from original (in most cases)
    # We just verify it returns a valid position
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2
    assert isinstance(new_position[0], int)
    assert isinstance(new_position[1], int)


def test_wall_collision_detection():
    """Test that wall collision is detected correctly."""
    collision = Collision(800, 600, 20)
    
    # Test position inside bounds - should not collide
    inside_position = (100, 100)
    assert not collision.check_wall_collision(inside_position)
    
    # Test position outside left bound - should collide
    outside_left = (-10, 100)
    assert collision.check_wall_collision(outside_left)
    
    # Test position outside right bound - should collide
    outside_right = (810, 100)
    assert collision.check_wall_collision(outside_right)
    
    # Test position outside top bound - should collide
    outside_top = (100, -10)
    assert collision.check_wall_collision(outside_top)
    
    # Test position outside bottom bound - should collide
    outside_bottom = (100, 610)
    assert collision.check_wall_collision(outside_bottom)


def test_self_collision_detection():
    """Test that self collision is detected correctly."""
    collision = Collision(800, 600, 20)
    
    # Create segments that form a simple self-collision
    segments = [(100, 100), (120, 100), (140, 100), (120, 100)]  # Head collides with segment
    
    # Test collision detection
    head_position = (120, 100)  # Same as middle segment
    assert collision.check_self_collision(head_position, segments)
    
    # Test no collision case
    head_position_no_collision = (200, 200)  # Not colliding with any segment
    assert not collision.check_self_collision(head_position_no_collision, segments)


def test_food_collision_detection():
    """Test that food collision is detected correctly."""
    collision = Collision(800, 600, 20)
    
    # Test collision case
    head_position = (100, 100)
    food_position = (100, 100)
    assert collision.check_food_collision(head_position, food_position)
    
    # Test no collision case
    head_position_no_collision = (100, 100)
    food_position_no_collision = (120, 120)
    assert not collision.check_food_collision(head_position_no_collision, food_position_no_collision)


def test_game_over_condition():
    """Test that game over condition is set correctly."""
    game = Game()
    
    # Initially game should not be over
    assert game.game_over is False
    
    # Simulate a wall collision
    # We'll directly test collision behavior without full game loop
    collision = Collision()
    
    # Test setting game over due to wall collision
    wall_collision_position = (-10, 100)  # Outside bounds
    
    # This would normally be checked in update() but we test the logic
    if collision.check_wall_collision(wall_collision_position):
        game.game_over = True
    
    assert game.game_over is True
    
    # Reset game
    game.restart_game()
    assert game.game_over is False


def test_game_restart():
    """Test that the game can be restarted correctly."""
    game = Game()
    
    # Set game over and increase score
    game.game_over = True
    game.score = 50
    
    # Store initial snake position
    initial_snake_position = game.snake.head
    
    # Restart the game
    game.restart_game()
    
    # Game state should be reset
    assert game.game_over is False
    assert game.score == 0
    
    # Snake should be reset to center
    expected_center = (game.screen_width // 2, game.screen_height // 2)
    assert game.snake.head == expected_center
    assert game.snake.direction == (1, 0)  # Reset direction


def test_runtime_wiring():
    """Test that all modules can be imported and work together."""
    # This test ensures that our imports work correctly
    # and that the modules are wired together as designed
    
    # These imports should not raise ImportError
    from python_snake_game import Game, Snake, Food, Collision
    
    # Create instances to ensure they work together
    game = Game()
    snake = Snake((100, 100), 20)
    food = Food(20, 800, 600)
    collision = Collision(800, 600, 20)
    
    # Basic functionality tests
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Test basic interaction between components
    snake.move()
    assert len(snake.segments) >= 1  # At least head exists
    
    food.generate_food(snake.segments)
    food_pos = food.get_position()
    assert isinstance(food_pos, tuple)
    assert len(food_pos) == 2


def test_protocol_compliance():
    """Test that the implementation complies with the protocol requirements."""
    # Test that we can create all required classes
    game = Game()
    snake = Snake((100, 100), 20)
    food = Food(20, 800, 600)
    collision = Collision(800, 600, 20)
    
    # Test that all classes have the required methods as per design
    assert hasattr(game, 'handle_input')
    assert hasattr(game, 'update')
    assert hasattr(game, 'render')
    assert hasattr(game, 'restart_game')
    assert hasattr(game, 'run_game')
    
    assert hasattr(snake, 'move')
    assert hasattr(snake, 'grow')
    assert hasattr(snake, 'change_direction')
    assert hasattr(snake, 'check_self_collision')
    assert hasattr(snake, 'reset')
    
    assert hasattr(food, 'generate_food')
    assert hasattr(food, 'get_position')
    
    assert hasattr(collision, 'check_wall_collision')
    assert hasattr(collision, 'check_self_collision')
    assert hasattr(collision, 'check_food_collision')
    
    # Test basic functionality that matches design
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert snake.segment_size == 20
    assert food.segment_size == 20
    assert collision.segment_size == 20
    
    # Test that the modules can be imported from the package
    from python_snake_game import Game, Snake, Food, Collision
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None