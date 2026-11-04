"""
Protocol-level test for the Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring that the core functionality
works as expected without UI dependencies.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert game.segment_size == 20
    assert game.score == 0
    assert game.running is False
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)


def test_snake_movement():
    """Test that the snake moves correctly."""
    game = Game(initial_snake_position=(200, 200))
    
    # Store initial position
    initial_head = game.snake.get_head_position()
    
    # Move the snake
    game.snake.move()
    
    # Check that head position has changed
    new_head = game.snake.get_head_position()
    assert new_head != initial_head
    assert new_head == (220, 200)  # Should move right by segment_size


def test_snake_growth():
    """Test that the snake grows when eating food."""
    game = Game(initial_snake_position=(200, 200))
    
    # Store initial body length
    initial_length = len(game.snake.get_body_positions())
    
    # Simulate eating food by directly calling grow
    game.snake.grow()
    
    # Check that body length increased
    new_length = len(game.snake.get_body_positions())
    assert new_length == initial_length + 1


def test_food_generation():
    """Test that food generates at a valid position."""
    game = Game()
    
    # Store old position
    old_position = game.food.get_position()
    
    # Generate new food
    game.food.generate_food()
    
    # Position should have changed
    new_position = game.food.get_position()
    assert new_position != old_position


def test_collision_detection():
    """Test basic collision detection functionality."""
    game = Game()
    
    # Test food collision (should be false initially)
    food_collision = game.collision.check_food_collision(game.snake, game.food)
    assert food_collision is False
    
    # Test wall collision (should be false initially)
    wall_collision = game.collision.check_wall_collision(game.snake)
    assert wall_collision is False
    
    # Test self collision (should be false initially)
    self_collision = game.collision.check_self_collision(game.snake)
    assert self_collision is False


def test_game_loop_integration():
    """Test integration of core game components."""
    game = Game(initial_snake_position=(200, 200))
    
    # Test that we can call update without errors
    game.update()
    
    # Test that we can call render without errors
    with patch('pygame.display.flip'):
        game.render()
    
    # Test that we can reset the game
    game.reset_game()
    assert game.score == 0
    assert game.running is False
    assert game.snake.get_head_position() == (400, 300)


def test_direction_change():
    """Test that snake direction changes correctly."""
    game = Game(initial_snake_position=(200, 200))
    
    # Store initial direction
    initial_direction = game.snake.direction
    
    # Change direction to up
    game.snake.change_direction((0, -1))
    
    # Direction should have changed
    assert game.snake.direction != initial_direction
    assert game.snake.direction == (0, -1)
    
    # Test preventing 180-degree turn
    game.snake.change_direction((0, 1))  # Should not change direction
    assert game.snake.direction == (0, -1)  # Still facing up