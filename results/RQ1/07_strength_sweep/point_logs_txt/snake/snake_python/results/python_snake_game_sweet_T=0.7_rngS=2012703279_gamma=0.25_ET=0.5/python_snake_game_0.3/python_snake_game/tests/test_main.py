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
    """Test that the game can be initialized without errors."""
    # Initialize Pygame
    pygame.init()
    
    # Create a game instance
    game = Game()
    
    # Verify game attributes are set correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert game.segment_size == 20
    assert game.initial_snake_length == 3
    
    # Verify game state is initialized
    assert game.score == 0
    assert game.game_over is False
    
    # Clean up
    pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize Pygame
    pygame.init()
    
    # Create a snake instance
    initial_position = (100, 100)
    snake = Snake(initial_position, 20)
    
    # Verify initial state
    assert snake.segments[0] == initial_position
    assert snake.direction == (1, 0)  # Should start moving right
    
    # Move the snake
    snake.move()
    
    # Verify movement
    expected_new_head = (120, 100)  # Moved 20 pixels to the right
    assert snake.segments[0] == expected_new_head
    
    # Clean up
    pygame.quit()


def test_food_generation():
    """Test that food can be generated within valid bounds."""
    # Initialize Pygame
    pygame.init()
    
    # Create a food instance
    food = Food(40, 30, 20)
    
    # Verify initial position is set
    assert food.position is not None
    
    # Generate new food
    old_position = food.position
    food.generate_food()
    
    # Verify new position is different
    assert food.position != old_position
    
    # Clean up
    pygame.quit()


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Initialize Pygame
    pygame.init()
    
    # Create a collision detector
    collision = Collision(40, 30, 20)
    
    # Test boundary collision
    snake_head = (-10, 100)  # Outside left boundary
    food_position = (200, 200)
    snake_body = [(100, 100), (80, 100)]
    
    result = collision.check_collision(snake_head, food_position, snake_body)
    
    assert result["boundary_collision"] is True
    assert result["food_collision"] is False
    assert result["self_collision"] is False
    
    # Test food collision
    snake_head = (200, 200)  # Same position as food
    food_position = (200, 200)
    snake_body = [(100, 100), (80, 100)]
    
    result = collision.check_collision(snake_head, food_position, snake_body)
    
    assert result["boundary_collision"] is False
    assert result["food_collision"] is True
    assert result["self_collision"] is False
    
    # Test self collision
    snake_head = (100, 100)  # Same position as body segment
    food_position = (200, 200)
    snake_body = [(100, 100), (80, 100)]
    
    result = collision.check_collision(snake_head, food_position, snake_body)
    
    assert result["boundary_collision"] is False
    assert result["food_collision"] is False
    assert result["self_collision"] is True
    
    # Clean up
    pygame.quit()


def test_game_integration():
    """Test integration of core game components."""
    # Initialize Pygame
    pygame.init()
    
    # Create a game instance
    game = Game()
    
    # Initialize game elements
    game._initialize_game_elements()
    
    # Verify components were created
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    
    # Verify snake initial state
    assert len(game.snake.segments) == 3  # Default initial length
    assert game.snake.direction == (1, 0)  # Should start moving right
    
    # Verify food position
    assert game.food.position is not None
    
    # Verify collision detector
    assert game.collision.grid_width == 40
    assert game.collision.grid_height == 30
    assert game.collision.segment_size == 20
    
    # Clean up
    pygame.quit()