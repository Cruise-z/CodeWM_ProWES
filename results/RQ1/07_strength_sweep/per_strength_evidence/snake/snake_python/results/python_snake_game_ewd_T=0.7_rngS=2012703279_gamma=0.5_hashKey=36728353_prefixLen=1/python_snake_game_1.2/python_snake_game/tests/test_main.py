"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
"""

import sys
from unittest.mock import patch, MagicMock
import pygame

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main components can be imported and instantiated."""
    # Test that we can import and create instances of all core classes
    snake = Snake((100, 100))
    food = Food()
    collision = Collision()
    game = Game()
    
    # Verify that objects are created correctly
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    assert isinstance(game, Game)
    
    # Verify default values
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.initial_snake_position == (400, 300)
    

def test_core_rule_snake_movement():
    """Test the basic snake movement functionality."""
    # Create a snake at position (100, 100)
    snake = Snake((100, 100))
    
    # Initial state
    assert snake.head == (100, 100)
    assert len(snake.segments) == 1
    
    # Move the snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # After moving right, head should be at (120, 100)
    assert snake.head == (120, 100)
    assert len(snake.segments) == 1
    
    # Move up
    snake.change_direction((0, -1))
    snake.move()
    
    # After moving up, head should be at (120, 80)
    assert snake.head == (120, 80)
    assert len(snake.segments) == 1


def test_core_rule_food_generation():
    """Test the basic food generation functionality."""
    food = Food()
    
    # Food should start as eaten
    assert food.is_eaten() is True
    
    # Generate food - we can't easily test the actual random generation
    # but we can verify the method exists and changes state
    food.mark_as_eaten()
    assert food.is_eaten() is True
    
    # Test that food can be marked as not eaten
    food._is_eaten = False
    assert food.is_eaten() is False


def test_core_rule_collision_detection():
    """Test basic collision detection functionality."""
    # Create a snake and food
    snake = Snake((100, 100))
    food = Food()
    
    # Position food at the same location as snake head
    food.position = (100, 100)
    food._is_eaten = False
    
    # Test snake-food collision
    collision_result = Collision.check_snake_food_collision(snake, food)
    assert collision_result is True
    
    # Test boundary collision - snake at boundary
    snake_boundary = Snake((0, 0))
    boundary_collision = Collision.check_snake_boundary_collision(snake_boundary, 800, 600)
    assert boundary_collision is False  # Not actually at boundary yet
    
    # Test self collision - snake with no segments (shouldn't happen in real game)
    snake_self = Snake((100, 100))
    self_collision = Collision.check_snake_self_collision(snake_self)
    assert self_collision is False


def test_game_initialization():
    """Test that the game initializes properly."""
    game = Game()
    
    # Check that all required components are initialized
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    
    # Check default game state
    assert game.score == 0
    assert game.game_over is False


def test_game_reset():
    """Test that the game can be reset properly."""
    game = Game()
    
    # Modify game state
    game.score = 50
    game.game_over = True
    
    # Reset the game
    game.reset_game()
    
    # Check that state is reset
    assert game.score == 0
    assert game.game_over is False
    assert game.snake.head == (400, 300)
    assert game.food.is_eaten() is True


def test_snake_growth():
    """Test that snake grows correctly when eating food."""
    snake = Snake((100, 100))
    
    # Initial state
    initial_segments = snake.segments
    assert len(initial_segments) == 1
    
    # Grow the snake
    snake.grow()
    
    # Should have one more segment
    new_segments = snake.segments
    assert len(new_segments) == 2
    assert new_segments[1] == (100, 100)  # Tail should be at original head position


def test_snake_direction_change():
    """Test that snake direction changes properly."""
    snake = Snake((100, 100))
    
    # Initial direction should be right
    assert snake._direction == (1, 0)
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake._direction == (0, -1)
    
    # Try to reverse direction (should not change)
    snake.change_direction((0, 1))  # Trying to go down
    assert snake._direction == (0, -1)  # Should remain up


def test_collision_check_all():
    """Test the comprehensive collision checking method."""
    snake = Snake((100, 100))
    food = Food()
    food.position = (100, 100)
    food._is_eaten = False
    
    # Check all collisions
    collisions = Collision.check_all_collisions(snake, food, 800, 600)
    
    # Should detect food collision
    assert collisions['food'] is True
    assert collisions['boundary'] is False
    assert collisions['self'] is False