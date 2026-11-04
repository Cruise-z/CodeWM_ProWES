"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the game initializes correctly."""
    # Create a game instance
    game = Game()
    
    # Verify game components are initialized
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake instance
    snake = Snake((10, 10))
    
    # Verify initial state
    assert snake.head == (10, 10)
    assert len(snake.segments) == 1
    
    # Move the snake
    snake.move()
    
    # Verify movement
    assert snake.head == (11, 10)  # Moving right by default


def test_food_generation():
    """Test food generation functionality."""
    # Create a food instance
    food = Food((20, 20), 20)
    
    # Verify initial position
    assert food.position is not None
    
    # Generate new food
    old_position = food.position
    food.generate_food()
    
    # Position should have changed
    assert food.position != old_position


def test_collision_detection():
    """Test collision detection functionality."""
    # Create collision detector
    collision = Collision((20, 20), 20)
    
    # Create a snake and food for testing
    snake = Snake((5, 5))
    food = Food((20, 20), 20)
    
    # Test collision with food (should be true when snake head matches food position)
    food._position = (5, 5)  # Set food position to match snake head
    assert collision.check_collision_with_food(snake, food) == True
    
    # Test collision with walls (should be false for valid position)
    assert collision.check_collision_with_walls(snake) == False
    
    # Test collision with self (should be false for single segment)
    assert collision.check_collision_with_self(snake) == False


def test_game_over_conditions():
    """Test game over conditions."""
    # Create a game instance
    game = Game()
    
    # Test initial game state
    assert game._game_over == False
    assert game._score == 0
    
    # Test snake self collision (manually trigger)
    snake = game._snake
    snake._segments = [(5, 5), (5, 6), (5, 5)]  # Create self collision
    
    # Check that collision detection works
    collision = game._collision
    assert collision.check_collision_with_self(snake) == True
    
    # Test wall collision (manually set snake outside bounds)
    snake._segments = [(-1, 5)]  # Head outside left boundary
    assert collision.check_collision_with_walls(snake) == True