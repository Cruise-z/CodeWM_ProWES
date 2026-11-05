"""
Protocol-level test for the Python Snake Game.

This test ensures basic runtime wiring and validates one small core rule
of the snake game implementation.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a game instance with default parameters
    game = Game()
    
    # Verify game attributes are set correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_size == 20
    assert game.initial_speed == 10
    
    # Verify game objects are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    
    # Verify game state
    assert game.score == 0
    assert game.game_over is False
    assert game.paused is False
    
    # Clean up
    pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a snake instance
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial state
    assert snake.head == (100, 100)
    assert len(snake.segments) == 1
    
    # Move the snake
    snake.move()
    
    # Verify movement
    assert snake.head == (120, 100)  # Should move right by segment_size
    
    # Change direction and move again
    snake.change_direction((0, -20))  # Move up
    snake.move()
    
    # Verify new position
    assert snake.head == (120, 80)
    
    # Clean up
    pygame.quit()


def test_food_generation():
    """Test food generation and positioning."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create food instance
    food = Food(grid_size=20, screen_width=800, screen_height=600)
    
    # Verify initial position is within bounds
    pos = food.position
    assert 0 <= pos[0] < 800
    assert 0 <= pos[1] < 600
    assert pos[0] % 20 == 0  # Should align with grid
    assert pos[1] % 20 == 0  # Should align with grid
    
    # Verify rect representation
    rect = food.get_rect()
    assert rect.x == pos[0]
    assert rect.y == pos[1]
    assert rect.width == 20
    assert rect.height == 20
    
    # Refresh food and verify new position
    old_pos = food.position
    food.refresh()
    new_pos = food.position
    
    # New position should be different (probabilistically)
    # Just ensure it's still within bounds and aligned
    assert 0 <= new_pos[0] < 800
    assert 0 <= new_pos[1] < 600
    assert new_pos[0] % 20 == 0
    assert new_pos[1] % 20 == 0
    
    # Clean up
    pygame.quit()


def test_collision_detection():
    """Test collision detection functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Test food collision
    snake_head = (100, 100)
    food_pos = (100, 100)
    result = Collision.check_food_collision(snake_head, food_pos, 20)
    assert result is True
    
    # Test non-collision
    snake_head = (100, 100)
    food_pos = (120, 100)
    result = Collision.check_food_collision(snake_head, food_pos, 20)
    assert result is False
    
    # Test self collision - no segments
    segments = [(100, 100)]
    result = Collision.check_self_collision(segments)
    assert result is False
    
    # Test self collision - with collision
    segments = [(100, 100), (80, 100), (60, 100), (100, 100)]
    result = Collision.check_self_collision(segments)
    assert result is True
    
    # Test self collision - without collision
    segments = [(100, 100), (80, 100), (60, 100), (40, 100)]
    result = Collision.check_self_collision(segments)
    assert result is False
    
    # Test wall collision - inside bounds
    head = (100, 100)
    result = Collision.check_wall_collision(head, 800, 600, 20)
    assert result is False
    
    # Test wall collision - outside bounds
    head = (820, 100)
    result = Collision.check_wall_collision(head, 800, 600, 20)
    assert result is True
    
    # Clean up
    pygame.quit()


def test_game_integration():
    """Test integration of core components in the game."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create game instance
    game = Game(screen_width=400, screen_height=300, grid_size=20)
    
    # Verify game objects are properly initialized
    assert game.snake.head == (100, 100)  # Default initial position
    assert game.food.position != (100, 100)  # Food shouldn't start at snake
    
    # Test that snake can move
    original_head = game.snake.head
    game.snake.move()
    assert game.snake.head != original_head
    
    # Test that food position changes when refreshed
    original_food_pos = game.food.position
    game.food.refresh()
    assert game.food.position != original_food_pos
    
    # Clean up
    pygame.quit()