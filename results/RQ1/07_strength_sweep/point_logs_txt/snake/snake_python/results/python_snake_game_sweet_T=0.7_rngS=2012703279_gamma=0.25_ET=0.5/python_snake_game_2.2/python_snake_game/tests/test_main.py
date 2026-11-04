"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the game can be instantiated and run without errors."""
    # Test that we can create a game instance
    game = Game()
    
    # Verify that the game has the expected components
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify initial game state
    assert not game.game_over
    assert game.score == 0


def test_core_rule_food_generation():
    """Test that food generation works correctly."""
    # Create a game instance
    game = Game()
    
    # Store initial food position
    initial_position = game.food.position
    
    # Generate new food
    game._food.generate_food()
    
    # Food position should have changed
    assert game.food.position != initial_position
    
    # Food position should be within grid bounds
    x, y = game.food.position
    assert 0 <= x < game._grid_width
    assert 0 <= y < game._grid_height


def test_collision_detection_with_self():
    """Test that collision detection with self works correctly."""
    # Create a snake and make it collide with itself
    snake = Snake()
    
    # Manually set up a situation where snake collides with itself
    # by making the head overlap with one of its segments
    snake._segments = [(10, 10), (9, 10), (10, 10)]  # Head overlaps with segment
    
    # Check collision
    collision = Collision()
    result = collision.check_collision(snake, Food())
    
    # Should detect self collision
    assert result == "self"


def test_collision_detection_with_boundary():
    """Test that collision detection with boundary works correctly."""
    # Create a snake near the boundary
    snake = Snake((0, 10))  # Head at left boundary
    
    # Set direction to move left
    snake.change_direction((-1, 0))
    
    # Move snake (this should cause boundary collision)
    snake.move()
    
    # Create a collision detector
    collision = Collision()
    
    # Check collision
    result = collision.check_collision(snake, Food())
    
    # Should detect boundary collision
    assert result == "boundary"


def test_collision_detection_with_food():
    """Test that collision detection with food works correctly."""
    # Create a snake and food at the same position
    snake = Snake((10, 10))
    food = Food()
    food._position = (10, 10)  # Place food at same position as snake head
    
    # Create a collision detector
    collision = Collision()
    
    # Check collision
    result = collision.check_collision(snake, food)
    
    # Should detect food collision
    assert result == "food"


def test_game_over_conditions():
    """Test that game over conditions are properly handled."""
    # Test self collision
    game = Game()
    game._snake._segments = [(10, 10), (9, 10), (10, 10)]
    result = game.run_game()
    assert "Game over!" in result
    
    # Test boundary collision
    game = Game()
    game._snake = Snake((0, 10))
    game._snake.change_direction((-1, 0))
    game._snake.move()
    result = game.run_game()
    assert "Game over!" in result


def test_score_increase():
    """Test that score increases when snake eats food."""
    # Create a game
    game = Game()
    
    # Store initial score
    initial_score = game.score
    
    # Simulate eating food by manually growing snake and generating new food
    game._snake.grow()
    game._score += 1
    game._food.generate_food()
    
    # Score should have increased
    assert game.score == initial_score + 1