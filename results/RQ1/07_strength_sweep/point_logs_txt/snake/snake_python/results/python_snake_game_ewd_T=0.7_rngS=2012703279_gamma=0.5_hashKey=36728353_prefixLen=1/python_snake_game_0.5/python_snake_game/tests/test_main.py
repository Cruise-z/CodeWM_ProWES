"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game can be properly
initialized and that core game mechanics work as expected.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that game objects are properly created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify screen dimensions
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_size == 20


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake instance
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial state
    assert len(snake.get_all_segments()) == 1
    assert snake.get_head_position() == (100, 100)
    
    # Move the snake and verify position changes
    snake.move()
    assert snake.get_head_position() == (120, 100)  # Moving right by 20 pixels
    
    # Change direction and move again
    snake.change_direction((0, -20))  # Move up
    snake.move()
    assert snake.get_head_position() == (120, 80)


def test_food_generation():
    """Test food generation functionality."""
    # Create food instance
    food = Food(grid_size=20, screen_width=800, screen_height=600)
    
    # Verify initial food position
    pos = food.get_position()
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    
    # Generate new food and verify it's different
    old_pos = food.get_position()
    food.generate_food()
    new_pos = food.get_position()
    
    # Positions should be different (though they might be the same due to randomness)
    # We mainly want to ensure no exception occurs and we get valid positions
    assert isinstance(new_pos, tuple)
    assert len(new_pos) == 2


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create necessary objects
    collision = Collision(screen_width=800, screen_height=600, grid_size=20)
    snake = Snake(initial_position=(100, 100), segment_size=20)
    food = Food(grid_size=20, screen_width=800, screen_height=600)
    
    # Test food collision (should be false initially)
    assert not collision.check_food_collision(snake, food)
    
    # Place food at snake head position
    food.position = (100, 100)
    
    # Now collision should be true
    assert collision.check_food_collision(snake, food)
    
    # Test boundary collision (snake at boundary)
    snake_bounded = Snake(initial_position=(-10, 100), segment_size=20)
    assert collision.check_boundary_collision(snake_bounded)
    
    # Test self collision (snake with itself)
    snake_self = Snake(initial_position=(100, 100), segment_size=20)
    snake_self.grow()  # Add a segment
    snake_self.move()  # Move so head hits the segment
    assert collision.check_self_collision(snake_self)


def test_game_over_conditions():
    """Test game over condition checking."""
    # Create objects
    collision = Collision(screen_width=800, screen_height=600, grid_size=20)
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Test boundary collision
    snake_bound = Snake(initial_position=(-10, 100), segment_size=20)
    assert collision.check_game_over(snake_bound)
    
    # Test self collision
    snake_self = Snake(initial_position=(100, 100), segment_size=20)
    snake_self.grow()
    snake_self.move()
    assert collision.check_game_over(snake_self)
    
    # Test normal case (no collision)
    assert not collision.check_game_over(snake)


def test_runtime_wiring():
    """Test that the runtime entry point can be called without errors."""
    # This test ensures that the basic runtime wiring works
    # We don't actually run the game loop here, just verify imports and basic setup
    
    # Import and create game instance
    game = Game()
    
    # Verify that we can access all required components
    assert hasattr(game, 'snake')
    assert hasattr(game, 'food')
    assert hasattr(game, 'collision')
    assert hasattr(game, 'running')
    assert hasattr(game, 'score')
    
    # Verify method existence
    assert callable(getattr(game, 'handle_input', None))
    assert callable(getattr(game, 'update', None))
    assert callable(getattr(game, 'render', None))
    assert callable(getattr(game, 'run_game', None))
    
    # Verify that pygame is properly initialized (this is a basic check)
    # We can't fully test pygame initialization without running the actual game
    # But we can ensure the screen is set up properly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_size == 20