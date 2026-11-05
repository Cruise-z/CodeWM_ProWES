"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring the protocol compliance
and minimal functionality requirements are met.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the game initializes correctly."""
    # Create a game instance with default screen size
    game = Game()
    
    # Verify that the game has the expected components
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')
    
    # Verify the components are of correct types
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify initial game state
    assert game._game_over is False
    assert game._score == 0


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake instance
    snake = Snake()
    
    # Verify initial state
    assert snake.head == (100, 100)
    assert len(snake.body) == 1
    
    # Move the snake
    snake.move()
    
    # Verify movement
    assert snake.head == (120, 100)  # Moved right by segment size (20)


def test_food_generation():
    """Test food generation functionality."""
    # Create a food instance
    food = Food()
    
    # Verify initial position is set
    assert hasattr(food, '_position')
    
    # Generate new food
    old_position = food.position
    food.generate_food()
    
    # Verify position changed
    assert food.position != old_position


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create collision detector
    collision = Collision()
    
    # Test no collision case
    result = collision.check_collision(
        snake_head=(100, 100),
        food_position=(200, 200),
        snake_body=[(100, 100), (80, 100)],
        boundary_check=False
    )
    assert result == "none"
    
    # Test food collision case
    result = collision.check_collision(
        snake_head=(100, 100),
        food_position=(100, 100),
        snake_body=[(100, 100), (80, 100)],
        boundary_check=False
    )
    assert result == "food"


def test_game_run():
    """Test that the game can be run (basic runtime wiring)."""
    # This test ensures the game can be initialized and run without errors
    # It doesn't actually run the full game loop due to pygame requirements
    game = Game()
    
    # Verify the game object exists and has required methods
    assert hasattr(game, 'run_game')
    assert hasattr(game, 'get_score')
    assert hasattr(game, 'reset')
    
    # Test that the game can be reset
    game.reset()
    assert game._game_over is False
    assert game._score == 0
    
    # Test that score getter works
    score = game.get_score()
    assert score == 0