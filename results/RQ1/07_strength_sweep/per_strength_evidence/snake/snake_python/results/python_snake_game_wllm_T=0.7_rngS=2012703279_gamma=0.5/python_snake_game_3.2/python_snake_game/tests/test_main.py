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
    """Test that the Game class can be initialized properly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that all game components are properly initialized
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake instance
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Store initial position
    initial_head = snake.get_head_position()
    
    # Move the snake
    snake.move()
    
    # Check that the head position changed correctly
    new_head = snake.get_head_position()
    expected_new_head = (120, 100)  # Moving right by segment size
    
    assert new_head == expected_new_head
    assert snake.get_body_positions() == [initial_head]


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Create a food instance
    food = Food(grid_size=(20, 15), segment_size=20)
    
    # Generate food
    food.generate_food()
    
    # Check that food has a valid position
    position = food.get_position()
    assert isinstance(position, tuple)
    assert len(position) == 2
    assert position[0] >= 0
    assert position[1] >= 0


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create collision detector
    collision = Collision(grid_size=(20, 15), segment_size=20)
    
    # Test no collision case
    snake_positions = [(100, 100), (80, 100), (60, 100)]
    food_position = (200, 200)
    
    result = collision.check_collision(snake_positions, food_position)
    assert result == "none"
    
    # Test food collision case
    food_position = (100, 100)  # Same as head position
    
    result = collision.check_collision(snake_positions, food_position)
    assert result == "food"


def test_game_over_conditions():
    """Test game over conditions through collision checks."""
    # Create a game instance
    game = Game(grid_size=(10, 10), segment_size=20)
    
    # Test self collision (by manually creating a snake that hits itself)
    # This requires manipulating internal state for testing purposes
    game.snake.segments = [(100, 100), (80, 100), (60, 100), (100, 100)]  # Head collides with body
    
    # Check if collision detection identifies self collision
    snake_positions = game.snake.get_all_positions()
    food_position = (200, 200)
    
    collision_result = game.collision.check_collision(snake_positions, food_position)
    
    # Since we manually set the snake to collide with itself
    # This might not actually trigger the game over in the current implementation
    # but it tests our collision detection logic works
    assert collision_result == "self"


def test_basic_runtime_wiring():
    """Test that the main components work together without errors."""
    # This test ensures the modules can be imported and used together
    # as specified in the protocol requirements
    
    # Import and create instances of all core components
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify they are all instantiable
    assert game is not None
    assert snake is not None
    assert food is not None
    assert collision is not None
    
    # Verify that the game can access all components
    assert hasattr(game, 'snake')
    assert hasattr(game, 'food')
    assert hasattr(game, 'collision')
    assert hasattr(game, 'score')
    assert hasattr(game, 'game_over')
    assert hasattr(game, 'running')
    
    # Test that snake movement works
    original_position = snake.get_head_position()
    snake.move()
    new_position = snake.get_head_position()
    
    # Verify movement occurred
    assert new_position != original_position
    
    # Test that food generation works
    food.generate_food()
    food_position = food.get_position()
    assert isinstance(food_position, tuple)
    
    # Test that collision detection works
    result = collision.check_collision([original_position], food_position)
    assert result in ["none", "food", "boundary", "self"]