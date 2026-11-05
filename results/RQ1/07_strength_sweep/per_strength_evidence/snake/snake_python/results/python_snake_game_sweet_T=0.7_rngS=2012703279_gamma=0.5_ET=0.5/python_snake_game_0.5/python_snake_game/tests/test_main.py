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
    
    # Verify that game components are properly initialized
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.running is False
    assert game.score == 0
    assert game.game_over is False


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake at the default position
    snake = Snake()
    
    # Store initial position
    initial_head = snake.get_head_position()
    
    # Move the snake
    snake.move()
    
    # Check that the head has moved in the correct direction (right by default)
    new_head = snake.get_head_position()
    assert new_head[0] == initial_head[0] + 20  # Should have moved 20 pixels right
    assert new_head[1] == initial_head[1]      # Y coordinate should remain the same


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Create food with default parameters
    food = Food()
    
    # Generate food and check that it has a valid position
    food.generate_food()
    position = food.get_position()
    
    # Position should be within the grid bounds
    assert isinstance(position, tuple)
    assert len(position) == 2
    assert position[0] % 20 == 0  # X coordinate should be multiple of segment size
    assert position[1] % 20 == 0  # Y coordinate should be multiple of segment size


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create game components
    collision = Collision(screen_width=800, screen_height=600)
    snake = Snake()
    food = Food()
    
    # Test snake-food collision (should be false initially)
    assert not collision.check_snake_food_collision(snake, food)
    
    # Test boundary collision (should be false initially)
    assert not collision.check_snake_boundary_collision(snake)
    
    # Test self collision (should be false initially)
    assert not collision.check_snake_self_collision(snake)


def test_game_loop_integration():
    """Test integration of core game components in a minimal way."""
    # Initialize pygame for this test
    pygame.init()
    
    try:
        # Create a minimal game instance
        game = Game(screen_width=400, screen_height=300, segment_size=20)
        
        # Verify game state is initialized correctly
        assert game.screen_width == 400
        assert game.screen_height == 300
        assert game.segment_size == 20
        
        # Verify snake is initialized correctly
        snake_segments = game.snake.get_all_segments()
        assert len(snake_segments) == 1  # Snake should start with one segment
        assert snake_segments[0] == (100, 100)  # Default initial position
        
        # Verify food is initialized
        food_position = game.food.get_position()
        assert isinstance(food_position, tuple)
        assert len(food_position) == 2
        
        # Verify collision handler is initialized
        assert game.collision.screen_width == 400
        assert game.collision.screen_height == 300
        assert game.collision.segment_size == 20
        
    finally:
        # Clean up pygame
        pygame.quit()